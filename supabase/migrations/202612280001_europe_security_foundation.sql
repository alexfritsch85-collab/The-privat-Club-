-- THE PRIVATE CLUB: Europe-ready provider directory and request foundation.
-- Apply in Supabase SQL Editor. Real providers must be manually vetted before status='verified'.
create extension if not exists pgcrypto;

create table if not exists public.club_countries (
  code text primary key check (code ~ '^[A-Z]{2}$'),
  name text not null,
  enabled boolean not null default false
);

insert into public.club_countries(code, name, enabled) values
 ('DE','Deutschland',true), ('AT','Österreich',false), ('CH','Schweiz',false),
 ('FR','Frankreich',false), ('ES','Spanien',false), ('IT','Italien',false),
 ('PT','Portugal',false), ('NL','Niederlande',false), ('BE','Belgien',false),
 ('LU','Luxemburg',false), ('IE','Irland',false), ('DK','Dänemark',false),
 ('SE','Schweden',false), ('NO','Norwegen',false), ('FI','Finnland',false),
 ('PL','Polen',false), ('CZ','Tschechien',false), ('GR','Griechenland',false)
on conflict (code) do update set name = excluded.name;

create table if not exists public.club_regions (
  id uuid primary key default gen_random_uuid(),
  country_code text not null references public.club_countries(code),
  code text not null,
  name text not null,
  unique(country_code, code)
);

insert into public.club_regions(country_code, code, name) values
 ('DE','BW','Baden-Württemberg'), ('DE','BY','Bayern'), ('DE','BE','Berlin'),
 ('DE','BB','Brandenburg'), ('DE','HB','Bremen'), ('DE','HH','Hamburg'),
 ('DE','HE','Hessen'), ('DE','MV','Mecklenburg-Vorpommern'), ('DE','NI','Niedersachsen'),
 ('DE','NW','Nordrhein-Westfalen'), ('DE','RP','Rheinland-Pfalz'), ('DE','SL','Saarland'),
 ('DE','SN','Sachsen'), ('DE','ST','Sachsen-Anhalt'), ('DE','SH','Schleswig-Holstein'),
 ('DE','TH','Thüringen')
on conflict (country_code, code) do update set name = excluded.name;

create table if not exists public.security_providers (
  id uuid primary key default gen_random_uuid(),
  legal_name text not null,
  public_name text not null,
  country_code text not null references public.club_countries(code),
  service_regions text[] not null default '{}',
  contact_email text,
  contact_phone text,
  website_url text,
  license_reference text,
  verification_status text not null default 'pending'
    check (verification_status in ('pending','in_review','verified','rejected','suspended')),
  verified_at timestamptz,
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now(),
  check (verification_status <> 'verified' or (license_reference is not null and verified_at is not null))
);

create table if not exists public.security_provider_users (
  provider_id uuid not null references public.security_providers(id) on delete cascade,
  user_id uuid not null references auth.users(id) on delete cascade,
  primary key(provider_id, user_id)
);

create table if not exists public.security_services (
  id uuid primary key default gen_random_uuid(),
  provider_id uuid not null references public.security_providers(id) on delete cascade,
  service_code text not null check (service_code in
    ('close_protection','vip_escort','security_driver','travel_security','event_security','security_team')),
  active boolean not null default false,
  unique(provider_id, service_code)
);

create table if not exists public.security_requests (
  id uuid primary key default gen_random_uuid(),
  member_id uuid not null references auth.users(id) on delete restrict,
  country_code text not null references public.club_countries(code),
  region_code text,
  city text not null,
  service_code text not null check (service_code in
    ('close_protection','vip_escort','security_driver','travel_security','event_security','security_team')),
  staffing_type text not null check (staffing_type in ('individual','team')),
  requested_start timestamptz not null,
  requested_end timestamptz,
  party_size integer check (party_size is null or party_size > 0),
  details text,
  status text not null default 'submitted'
    check (status in ('submitted','reviewing','provider_match_pending','offer_sent','confirmed','completed','cancelled','declined')),
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now(),
  check (requested_end is null or requested_end > requested_start),
  check (region_code is null or country_code <> 'DE' or region_code in
    ('BW','BY','BE','BB','HB','HH','HE','MV','NI','NW','RP','SL','SN','ST','SH','TH'))
);

create table if not exists public.security_request_assignments (
  request_id uuid not null references public.security_requests(id) on delete cascade,
  provider_id uuid not null references public.security_providers(id) on delete restrict,
  assigned_at timestamptz not null default now(),
  primary key(request_id, provider_id)
);

create index if not exists security_requests_member_created_idx
  on public.security_requests(member_id, created_at desc);
create index if not exists security_requests_search_idx
  on public.security_requests(country_code, region_code, city, status);
create index if not exists security_providers_country_status_idx
  on public.security_providers(country_code, verification_status);

alter table public.club_countries enable row level security;
alter table public.club_regions enable row level security;
alter table public.security_providers enable row level security;
alter table public.security_provider_users enable row level security;
alter table public.security_services enable row level security;
alter table public.security_requests enable row level security;
alter table public.security_request_assignments enable row level security;

-- Public app can read only enabled countries and their regions.
drop policy if exists "enabled countries readable" on public.club_countries;
create policy "enabled countries readable" on public.club_countries
  for select using (enabled);
drop policy if exists "regions of enabled countries readable" on public.club_regions;
create policy "regions of enabled countries readable" on public.club_regions
  for select using (exists (select 1 from public.club_countries c where c.code = country_code and c.enabled));

-- Only verified provider profiles and active service listings are visible to signed-in members.
drop policy if exists "verified providers readable" on public.security_providers;
create policy "verified providers readable" on public.security_providers
  for select to authenticated using (verification_status = 'verified');
drop policy if exists "active services of verified providers readable" on public.security_services;
create policy "active services of verified providers readable" on public.security_services
  for select to authenticated using (
    active and exists (select 1 from public.security_providers p
      where p.id = provider_id and p.verification_status = 'verified')
  );

-- Provider users can see only their own provider-user link.
drop policy if exists "provider users see own link" on public.security_provider_users;
create policy "provider users see own link" on public.security_provider_users
  for select to authenticated using (user_id = auth.uid());

-- Members can create and read only their own requests.
drop policy if exists "members create own requests" on public.security_requests;
create policy "members create own requests" on public.security_requests
  for insert to authenticated with check (member_id = auth.uid());
drop policy if exists "members read own requests" on public.security_requests;
create policy "members read own requests" on public.security_requests
  for select to authenticated using (member_id = auth.uid());

-- An assigned, authenticated provider can read only requests assigned to its account.
drop policy if exists "assigned providers read assigned requests" on public.security_requests;
create policy "assigned providers read assigned requests" on public.security_requests
  for select to authenticated using (
    exists (
      select 1 from public.security_request_assignments a
      join public.security_provider_users pu on pu.provider_id = a.provider_id
      where a.request_id = id and pu.user_id = auth.uid()
    )
  );

drop policy if exists "providers read own assignments" on public.security_request_assignments;
create policy "providers read own assignments" on public.security_request_assignments
  for select to authenticated using (
    exists (select 1 from public.security_provider_users pu
      where pu.provider_id = provider_id and pu.user_id = auth.uid())
  );

-- Provider onboarding, verification, matching and status changes are intentionally
-- service-role/admin operations; never expose the Supabase service-role key in the app.
