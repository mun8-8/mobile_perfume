drop extension if exists "pg_net";

create sequence "public"."perfume_categories_perfume_category_id_seq";

create sequence "public"."perfume_notes_perfume_note_id_seq";

create sequence "public"."perfumes_perfume_id_seq";

create sequence "public"."recommendation_results_recommendation_id_seq";

create sequence "public"."saved_perfumes_saved_id_seq";

create sequence "public"."scent_categories_category_id_seq";

create sequence "public"."scents_scent_id_seq";

create sequence "public"."secondary_categories_secondary_id_seq";

create sequence "public"."user_preference_tests_test_id_seq";

create sequence "public"."user_test_additional_categories_additional_category_id_seq";

create sequence "public"."user_test_main_choice_main_choice_id_seq";


  create table "public"."perfume_categories" (
    "perfume_category_id" integer not null default nextval('public.perfume_categories_perfume_category_id_seq'::regclass),
    "perfume_id" bigint,
    "category" character varying(30) not null
      );


alter table "public"."perfume_categories" enable row level security;


  create table "public"."perfume_notes" (
    "perfume_note_id" integer not null default nextval('public.perfume_notes_perfume_note_id_seq'::regclass),
    "perfume_id" integer not null,
    "scent_id" integer not null,
    "note_type" character varying(20) not null
      );


alter table "public"."perfume_notes" enable row level security;


  create table "public"."perfumes" (
    "perfume_id" integer not null default nextval('public.perfumes_perfume_id_seq'::regclass),
    "brand" character varying(100) not null,
    "perfume_name" character varying(200) not null,
    "top_note" text,
    "middle_note" text,
    "base_note" text,
    "mood" text
      );


alter table "public"."perfumes" enable row level security;


  create table "public"."recommendation_history" (
    "history_id" bigint generated always as identity not null,
    "user_id" uuid,
    "category" text,
    "detail_scent" text,
    "timing" text,
    "sub_scent" text,
    "created_at" timestamp with time zone default now(),
    "recommended_perfumes" text
      );


alter table "public"."recommendation_history" enable row level security;


  create table "public"."recommendation_results" (
    "recommendation_id" integer not null default nextval('public.recommendation_results_recommendation_id_seq'::regclass),
    "test_id" integer not null,
    "perfume_id" integer not null,
    "recommendation_score" integer not null,
    "created_at" timestamp without time zone default CURRENT_TIMESTAMP
      );


alter table "public"."recommendation_results" enable row level security;


  create table "public"."saved_perfumes" (
    "saved_id" integer not null default nextval('public.saved_perfumes_saved_id_seq'::regclass),
    "user_id" uuid not null,
    "perfume_id" integer not null,
    "created_at" timestamp without time zone default CURRENT_TIMESTAMP
      );


alter table "public"."saved_perfumes" enable row level security;


  create table "public"."scent_categories" (
    "category_id" integer not null default nextval('public.scent_categories_category_id_seq'::regclass),
    "category_name" character varying(50) not null
      );


alter table "public"."scent_categories" enable row level security;


  create table "public"."scents" (
    "scent_id" integer not null default nextval('public.scents_scent_id_seq'::regclass),
    "category_id" integer,
    "scent_name_en" character varying(100),
    "scent_name_ko" character varying(100)
      );


alter table "public"."scents" enable row level security;


  create table "public"."secondary_categories" (
    "secondary_id" integer not null default nextval('public.secondary_categories_secondary_id_seq'::regclass),
    "secondary_name" character varying(50) not null
      );


alter table "public"."secondary_categories" enable row level security;


  create table "public"."user_preference_tests" (
    "test_id" integer not null default nextval('public.user_preference_tests_test_id_seq'::regclass),
    "user_id" uuid,
    "created_at" timestamp without time zone default CURRENT_TIMESTAMP,
    "category" text,
    "detail_scent" text,
    "timing" text,
    "sub_scent" text
      );


alter table "public"."user_preference_tests" enable row level security;


  create table "public"."user_test_additional_categories" (
    "additional_category_id" integer not null default nextval('public.user_test_additional_categories_additional_category_id_seq'::regclass),
    "test_id" integer not null,
    "secondary_id" integer not null
      );


alter table "public"."user_test_additional_categories" enable row level security;


  create table "public"."user_test_main_choice" (
    "main_choice_id" integer not null default nextval('public.user_test_main_choice_main_choice_id_seq'::regclass),
    "test_id" integer not null,
    "category_id" integer not null,
    "scent_id" integer not null,
    "preferred_note_type" character varying(20)
      );


alter table "public"."user_test_main_choice" enable row level security;


  create table "public"."users" (
    "user_id" uuid not null,
    "email" text not null,
    "nickname" text,
    "created_at" timestamp without time zone default now()
      );


alter table "public"."users" enable row level security;

alter sequence "public"."perfume_categories_perfume_category_id_seq" owned by "public"."perfume_categories"."perfume_category_id";

alter sequence "public"."perfume_notes_perfume_note_id_seq" owned by "public"."perfume_notes"."perfume_note_id";

alter sequence "public"."perfumes_perfume_id_seq" owned by "public"."perfumes"."perfume_id";

alter sequence "public"."recommendation_results_recommendation_id_seq" owned by "public"."recommendation_results"."recommendation_id";

alter sequence "public"."saved_perfumes_saved_id_seq" owned by "public"."saved_perfumes"."saved_id";

alter sequence "public"."scent_categories_category_id_seq" owned by "public"."scent_categories"."category_id";

alter sequence "public"."scents_scent_id_seq" owned by "public"."scents"."scent_id";

alter sequence "public"."secondary_categories_secondary_id_seq" owned by "public"."secondary_categories"."secondary_id";

alter sequence "public"."user_preference_tests_test_id_seq" owned by "public"."user_preference_tests"."test_id";

alter sequence "public"."user_test_additional_categories_additional_category_id_seq" owned by "public"."user_test_additional_categories"."additional_category_id";

alter sequence "public"."user_test_main_choice_main_choice_id_seq" owned by "public"."user_test_main_choice"."main_choice_id";

CREATE UNIQUE INDEX perfume_categories_pkey ON public.perfume_categories USING btree (perfume_category_id);

CREATE UNIQUE INDEX perfume_notes_pkey ON public.perfume_notes USING btree (perfume_note_id);

CREATE UNIQUE INDEX perfumes_pkey ON public.perfumes USING btree (perfume_id);

CREATE UNIQUE INDEX recommendation_history_pkey ON public.recommendation_history USING btree (history_id);

CREATE UNIQUE INDEX recommendation_results_pkey ON public.recommendation_results USING btree (recommendation_id);

CREATE UNIQUE INDEX saved_perfumes_pkey ON public.saved_perfumes USING btree (saved_id);

CREATE UNIQUE INDEX saved_perfumes_unique ON public.saved_perfumes USING btree (user_id, perfume_id);

CREATE UNIQUE INDEX saved_perfumes_user_id_perfume_id_key ON public.saved_perfumes USING btree (user_id, perfume_id);

CREATE UNIQUE INDEX saved_perfumes_user_perfume_unique ON public.saved_perfumes USING btree (user_id, perfume_id);

CREATE UNIQUE INDEX scent_categories_category_name_key ON public.scent_categories USING btree (category_name);

CREATE UNIQUE INDEX scent_categories_pkey ON public.scent_categories USING btree (category_id);

CREATE UNIQUE INDEX scents_pkey ON public.scents USING btree (scent_id);

CREATE UNIQUE INDEX secondary_categories_pkey ON public.secondary_categories USING btree (secondary_id);

CREATE UNIQUE INDEX secondary_categories_secondary_name_key ON public.secondary_categories USING btree (secondary_name);

CREATE UNIQUE INDEX user_preference_tests_pkey ON public.user_preference_tests USING btree (test_id);

CREATE UNIQUE INDEX user_test_additional_categories_pkey ON public.user_test_additional_categories USING btree (additional_category_id);

CREATE UNIQUE INDEX user_test_main_choice_pkey ON public.user_test_main_choice USING btree (main_choice_id);

CREATE UNIQUE INDEX users_email_key ON public.users USING btree (email);

CREATE UNIQUE INDEX users_pkey ON public.users USING btree (user_id);

alter table "public"."perfume_categories" add constraint "perfume_categories_pkey" PRIMARY KEY using index "perfume_categories_pkey";

alter table "public"."perfume_notes" add constraint "perfume_notes_pkey" PRIMARY KEY using index "perfume_notes_pkey";

alter table "public"."perfumes" add constraint "perfumes_pkey" PRIMARY KEY using index "perfumes_pkey";

alter table "public"."recommendation_history" add constraint "recommendation_history_pkey" PRIMARY KEY using index "recommendation_history_pkey";

alter table "public"."recommendation_results" add constraint "recommendation_results_pkey" PRIMARY KEY using index "recommendation_results_pkey";

alter table "public"."saved_perfumes" add constraint "saved_perfumes_pkey" PRIMARY KEY using index "saved_perfumes_pkey";

alter table "public"."scent_categories" add constraint "scent_categories_pkey" PRIMARY KEY using index "scent_categories_pkey";

alter table "public"."scents" add constraint "scents_pkey" PRIMARY KEY using index "scents_pkey";

alter table "public"."secondary_categories" add constraint "secondary_categories_pkey" PRIMARY KEY using index "secondary_categories_pkey";

alter table "public"."user_preference_tests" add constraint "user_preference_tests_pkey" PRIMARY KEY using index "user_preference_tests_pkey";

alter table "public"."user_test_additional_categories" add constraint "user_test_additional_categories_pkey" PRIMARY KEY using index "user_test_additional_categories_pkey";

alter table "public"."user_test_main_choice" add constraint "user_test_main_choice_pkey" PRIMARY KEY using index "user_test_main_choice_pkey";

alter table "public"."users" add constraint "users_pkey" PRIMARY KEY using index "users_pkey";

alter table "public"."perfume_categories" add constraint "perfume_categories_perfume_id_fkey" FOREIGN KEY (perfume_id) REFERENCES public.perfumes(perfume_id) ON DELETE CASCADE not valid;

alter table "public"."perfume_categories" validate constraint "perfume_categories_perfume_id_fkey";

alter table "public"."perfume_notes" add constraint "perfume_notes_note_type_check" CHECK (((note_type)::text = ANY ((ARRAY['top'::character varying, 'middle'::character varying, 'base'::character varying])::text[]))) not valid;

alter table "public"."perfume_notes" validate constraint "perfume_notes_note_type_check";

alter table "public"."perfume_notes" add constraint "perfume_notes_perfume_id_fkey" FOREIGN KEY (perfume_id) REFERENCES public.perfumes(perfume_id) ON DELETE CASCADE not valid;

alter table "public"."perfume_notes" validate constraint "perfume_notes_perfume_id_fkey";

alter table "public"."perfume_notes" add constraint "perfume_notes_scent_id_fkey" FOREIGN KEY (scent_id) REFERENCES public.scents(scent_id) ON DELETE CASCADE not valid;

alter table "public"."perfume_notes" validate constraint "perfume_notes_scent_id_fkey";

alter table "public"."recommendation_history" add constraint "recommendation_history_user_id_fkey" FOREIGN KEY (user_id) REFERENCES auth.users(id) not valid;

alter table "public"."recommendation_history" validate constraint "recommendation_history_user_id_fkey";

alter table "public"."recommendation_results" add constraint "recommendation_results_perfume_id_fkey" FOREIGN KEY (perfume_id) REFERENCES public.perfumes(perfume_id) ON DELETE CASCADE not valid;

alter table "public"."recommendation_results" validate constraint "recommendation_results_perfume_id_fkey";

alter table "public"."recommendation_results" add constraint "recommendation_results_test_id_fkey" FOREIGN KEY (test_id) REFERENCES public.user_preference_tests(test_id) ON DELETE CASCADE not valid;

alter table "public"."recommendation_results" validate constraint "recommendation_results_test_id_fkey";

alter table "public"."saved_perfumes" add constraint "saved_perfumes_perfume_id_fkey" FOREIGN KEY (perfume_id) REFERENCES public.perfumes(perfume_id) ON DELETE CASCADE not valid;

alter table "public"."saved_perfumes" validate constraint "saved_perfumes_perfume_id_fkey";

alter table "public"."saved_perfumes" add constraint "saved_perfumes_unique" UNIQUE using index "saved_perfumes_unique";

alter table "public"."saved_perfumes" add constraint "saved_perfumes_user_id_fkey" FOREIGN KEY (user_id) REFERENCES auth.users(id) not valid;

alter table "public"."saved_perfumes" validate constraint "saved_perfumes_user_id_fkey";

alter table "public"."saved_perfumes" add constraint "saved_perfumes_user_id_perfume_id_key" UNIQUE using index "saved_perfumes_user_id_perfume_id_key";

alter table "public"."scent_categories" add constraint "scent_categories_category_name_key" UNIQUE using index "scent_categories_category_name_key";

alter table "public"."scents" add constraint "scents_category_id_fkey" FOREIGN KEY (category_id) REFERENCES public.scent_categories(category_id) not valid;

alter table "public"."scents" validate constraint "scents_category_id_fkey";

alter table "public"."secondary_categories" add constraint "secondary_categories_secondary_name_key" UNIQUE using index "secondary_categories_secondary_name_key";

alter table "public"."user_preference_tests" add constraint "user_preference_tests_user_id_fkey" FOREIGN KEY (user_id) REFERENCES public.users(user_id) ON DELETE CASCADE not valid;

alter table "public"."user_preference_tests" validate constraint "user_preference_tests_user_id_fkey";

alter table "public"."user_test_additional_categories" add constraint "user_test_additional_categories_secondary_id_fkey" FOREIGN KEY (secondary_id) REFERENCES public.secondary_categories(secondary_id) not valid;

alter table "public"."user_test_additional_categories" validate constraint "user_test_additional_categories_secondary_id_fkey";

alter table "public"."user_test_additional_categories" add constraint "user_test_additional_categories_test_id_fkey" FOREIGN KEY (test_id) REFERENCES public.user_preference_tests(test_id) ON DELETE CASCADE not valid;

alter table "public"."user_test_additional_categories" validate constraint "user_test_additional_categories_test_id_fkey";

alter table "public"."user_test_main_choice" add constraint "user_test_main_choice_category_id_fkey" FOREIGN KEY (category_id) REFERENCES public.scent_categories(category_id) not valid;

alter table "public"."user_test_main_choice" validate constraint "user_test_main_choice_category_id_fkey";

alter table "public"."user_test_main_choice" add constraint "user_test_main_choice_preferred_note_type_check" CHECK (((preferred_note_type)::text = ANY ((ARRAY['top'::character varying, 'middle'::character varying, 'base'::character varying])::text[]))) not valid;

alter table "public"."user_test_main_choice" validate constraint "user_test_main_choice_preferred_note_type_check";

alter table "public"."user_test_main_choice" add constraint "user_test_main_choice_scent_id_fkey" FOREIGN KEY (scent_id) REFERENCES public.scents(scent_id) not valid;

alter table "public"."user_test_main_choice" validate constraint "user_test_main_choice_scent_id_fkey";

alter table "public"."user_test_main_choice" add constraint "user_test_main_choice_test_id_fkey" FOREIGN KEY (test_id) REFERENCES public.user_preference_tests(test_id) ON DELETE CASCADE not valid;

alter table "public"."user_test_main_choice" validate constraint "user_test_main_choice_test_id_fkey";

alter table "public"."users" add constraint "users_email_key" UNIQUE using index "users_email_key";

set check_function_bodies = off;

CREATE OR REPLACE FUNCTION public.get_recommended_perfume(p_category text)
 RETURNS TABLE(perfume_id bigint, perfume_name text, brand text, score integer)
 LANGUAGE plpgsql
AS $function$
BEGIN
    RETURN QUERY
    SELECT
        p.perfume_id,
        p.perfume_name,
        p.brand,
        COUNT(*)::INT AS score
    FROM perfumes p
    JOIN perfume_categories pc
        ON p.perfume_id = pc.perfume_id
    WHERE pc.category = p_category
    GROUP BY p.perfume_id, p.perfume_name, p.brand
    ORDER BY score DESC, p.perfume_id
    LIMIT 1;
END;
$function$
;

CREATE OR REPLACE FUNCTION public.get_recommended_perfumes(p_category text, p_detail_scent text, p_timing text, p_sub_scent text)
 RETURNS TABLE(perfume_id bigint, perfume_name text, brand text, top_notes text, middle_notes text, base_notes text, mood text, score integer)
 LANGUAGE sql
AS $function$

WITH perfume_scores AS (

    SELECT
        p.perfume_id,
        p.perfume_name,
        p.brand,
        p.top_note,
        p.middle_note,
        p.base_note,
        p.mood,

        (
            CASE
                WHEN EXISTS (
                    SELECT 1
                    FROM perfume_categories pc
                    WHERE pc.perfume_id = p.perfume_id
                    AND pc.category = p_category
                )
                THEN 30
                ELSE 0
            END

            +

            CASE
                WHEN
                    p.top_note ILIKE '%' || p_detail_scent || '%'
                    OR
                    p.middle_note ILIKE '%' || p_detail_scent || '%'
                    OR
                    p.base_note ILIKE '%' || p_detail_scent || '%'
                THEN 40
                ELSE 0
            END

            +

            CASE
                WHEN
                    (
                        p_timing = 'Top'
                        AND p.top_note ILIKE '%' || p_detail_scent || '%'
                    )
                    OR
                    (
                        p_timing = 'Middle'
                        AND p.middle_note ILIKE '%' || p_detail_scent || '%'
                    )
                    OR
                    (
                        p_timing = 'Base'
                        AND p.base_note ILIKE '%' || p_detail_scent || '%'
                    )
                THEN 20
                ELSE 0
            END

            +

            CASE
                WHEN
                    p.top_note ILIKE '%' || p_sub_scent || '%'
                    OR
                    p.middle_note ILIKE '%' || p_sub_scent || '%'
                    OR
                    p.base_note ILIKE '%' || p_sub_scent || '%'
                THEN 10
                ELSE 0
            END

        )::INTEGER AS score

    FROM perfumes p
)

SELECT
    perfume_id,
    perfume_name,
    brand,
    top_note AS top_notes,
    middle_note AS middle_notes,
    base_note AS base_notes,
    mood,
    score

FROM perfume_scores

WHERE score >= 30

ORDER BY score DESC,
         perfume_name

LIMIT 5;

$function$
;

create or replace view "public"."recommended_perfumes" as  SELECT perfume_id,
    perfume_name,
    brand,
    (((
        CASE
            WHEN (EXISTS ( SELECT 1
               FROM public.perfume_categories pc
              WHERE ((pc.perfume_id = p.perfume_id) AND ((pc.category)::text = 'Musk'::text)))) THEN 40
            ELSE 0
        END +
        CASE
            WHEN (EXISTS ( SELECT 1
               FROM public.perfume_notes pn
              WHERE ((pn.perfume_id = p.perfume_id) AND (pn.scent_id = 19)))) THEN 30
            ELSE 0
        END) +
        CASE
            WHEN (EXISTS ( SELECT 1
               FROM public.perfume_notes pn
              WHERE ((pn.perfume_id = p.perfume_id) AND ((pn.note_type)::text = 'top'::text)))) THEN 20
            ELSE 0
        END) +
        CASE
            WHEN (EXISTS ( SELECT 1
               FROM (public.perfume_notes pn
                 JOIN public.scents s ON ((pn.scent_id = s.scent_id)))
              WHERE ((pn.perfume_id = p.perfume_id) AND (s.category_id = 1)))) THEN 10
            ELSE 0
        END) AS score,
    COALESCE(( SELECT string_agg((s.scent_name_ko)::text, ', '::text) AS string_agg
           FROM (public.perfume_notes pn
             JOIN public.scents s ON ((pn.scent_id = s.scent_id)))
          WHERE ((pn.perfume_id = p.perfume_id) AND ((pn.note_type)::text = 'top'::text))), ''::text) AS top_notes,
    COALESCE(( SELECT string_agg((s.scent_name_ko)::text, ', '::text) AS string_agg
           FROM (public.perfume_notes pn
             JOIN public.scents s ON ((pn.scent_id = s.scent_id)))
          WHERE ((pn.perfume_id = p.perfume_id) AND ((pn.note_type)::text = 'middle'::text))), ''::text) AS middle_notes,
    COALESCE(( SELECT string_agg((s.scent_name_ko)::text, ', '::text) AS string_agg
           FROM (public.perfume_notes pn
             JOIN public.scents s ON ((pn.scent_id = s.scent_id)))
          WHERE ((pn.perfume_id = p.perfume_id) AND ((pn.note_type)::text = 'base'::text))), ''::text) AS base_notes
   FROM public.perfumes p;


grant delete on table "public"."perfume_categories" to "anon";

grant insert on table "public"."perfume_categories" to "anon";

grant references on table "public"."perfume_categories" to "anon";

grant select on table "public"."perfume_categories" to "anon";

grant trigger on table "public"."perfume_categories" to "anon";

grant truncate on table "public"."perfume_categories" to "anon";

grant update on table "public"."perfume_categories" to "anon";

grant delete on table "public"."perfume_categories" to "authenticated";

grant insert on table "public"."perfume_categories" to "authenticated";

grant references on table "public"."perfume_categories" to "authenticated";

grant select on table "public"."perfume_categories" to "authenticated";

grant trigger on table "public"."perfume_categories" to "authenticated";

grant truncate on table "public"."perfume_categories" to "authenticated";

grant update on table "public"."perfume_categories" to "authenticated";

grant delete on table "public"."perfume_categories" to "service_role";

grant insert on table "public"."perfume_categories" to "service_role";

grant references on table "public"."perfume_categories" to "service_role";

grant select on table "public"."perfume_categories" to "service_role";

grant trigger on table "public"."perfume_categories" to "service_role";

grant truncate on table "public"."perfume_categories" to "service_role";

grant update on table "public"."perfume_categories" to "service_role";

grant delete on table "public"."perfume_notes" to "anon";

grant insert on table "public"."perfume_notes" to "anon";

grant references on table "public"."perfume_notes" to "anon";

grant select on table "public"."perfume_notes" to "anon";

grant trigger on table "public"."perfume_notes" to "anon";

grant truncate on table "public"."perfume_notes" to "anon";

grant update on table "public"."perfume_notes" to "anon";

grant delete on table "public"."perfume_notes" to "authenticated";

grant insert on table "public"."perfume_notes" to "authenticated";

grant references on table "public"."perfume_notes" to "authenticated";

grant select on table "public"."perfume_notes" to "authenticated";

grant trigger on table "public"."perfume_notes" to "authenticated";

grant truncate on table "public"."perfume_notes" to "authenticated";

grant update on table "public"."perfume_notes" to "authenticated";

grant delete on table "public"."perfume_notes" to "service_role";

grant insert on table "public"."perfume_notes" to "service_role";

grant references on table "public"."perfume_notes" to "service_role";

grant select on table "public"."perfume_notes" to "service_role";

grant trigger on table "public"."perfume_notes" to "service_role";

grant truncate on table "public"."perfume_notes" to "service_role";

grant update on table "public"."perfume_notes" to "service_role";

grant delete on table "public"."perfumes" to "anon";

grant insert on table "public"."perfumes" to "anon";

grant references on table "public"."perfumes" to "anon";

grant select on table "public"."perfumes" to "anon";

grant trigger on table "public"."perfumes" to "anon";

grant truncate on table "public"."perfumes" to "anon";

grant update on table "public"."perfumes" to "anon";

grant delete on table "public"."perfumes" to "authenticated";

grant insert on table "public"."perfumes" to "authenticated";

grant references on table "public"."perfumes" to "authenticated";

grant select on table "public"."perfumes" to "authenticated";

grant trigger on table "public"."perfumes" to "authenticated";

grant truncate on table "public"."perfumes" to "authenticated";

grant update on table "public"."perfumes" to "authenticated";

grant delete on table "public"."perfumes" to "service_role";

grant insert on table "public"."perfumes" to "service_role";

grant references on table "public"."perfumes" to "service_role";

grant select on table "public"."perfumes" to "service_role";

grant trigger on table "public"."perfumes" to "service_role";

grant truncate on table "public"."perfumes" to "service_role";

grant update on table "public"."perfumes" to "service_role";

grant delete on table "public"."recommendation_history" to "anon";

grant insert on table "public"."recommendation_history" to "anon";

grant references on table "public"."recommendation_history" to "anon";

grant select on table "public"."recommendation_history" to "anon";

grant trigger on table "public"."recommendation_history" to "anon";

grant truncate on table "public"."recommendation_history" to "anon";

grant update on table "public"."recommendation_history" to "anon";

grant delete on table "public"."recommendation_history" to "authenticated";

grant insert on table "public"."recommendation_history" to "authenticated";

grant references on table "public"."recommendation_history" to "authenticated";

grant select on table "public"."recommendation_history" to "authenticated";

grant trigger on table "public"."recommendation_history" to "authenticated";

grant truncate on table "public"."recommendation_history" to "authenticated";

grant update on table "public"."recommendation_history" to "authenticated";

grant delete on table "public"."recommendation_history" to "service_role";

grant insert on table "public"."recommendation_history" to "service_role";

grant references on table "public"."recommendation_history" to "service_role";

grant select on table "public"."recommendation_history" to "service_role";

grant trigger on table "public"."recommendation_history" to "service_role";

grant truncate on table "public"."recommendation_history" to "service_role";

grant update on table "public"."recommendation_history" to "service_role";

grant delete on table "public"."recommendation_results" to "anon";

grant insert on table "public"."recommendation_results" to "anon";

grant references on table "public"."recommendation_results" to "anon";

grant select on table "public"."recommendation_results" to "anon";

grant trigger on table "public"."recommendation_results" to "anon";

grant truncate on table "public"."recommendation_results" to "anon";

grant update on table "public"."recommendation_results" to "anon";

grant delete on table "public"."recommendation_results" to "authenticated";

grant insert on table "public"."recommendation_results" to "authenticated";

grant references on table "public"."recommendation_results" to "authenticated";

grant select on table "public"."recommendation_results" to "authenticated";

grant trigger on table "public"."recommendation_results" to "authenticated";

grant truncate on table "public"."recommendation_results" to "authenticated";

grant update on table "public"."recommendation_results" to "authenticated";

grant delete on table "public"."recommendation_results" to "service_role";

grant insert on table "public"."recommendation_results" to "service_role";

grant references on table "public"."recommendation_results" to "service_role";

grant select on table "public"."recommendation_results" to "service_role";

grant trigger on table "public"."recommendation_results" to "service_role";

grant truncate on table "public"."recommendation_results" to "service_role";

grant update on table "public"."recommendation_results" to "service_role";

grant delete on table "public"."saved_perfumes" to "anon";

grant insert on table "public"."saved_perfumes" to "anon";

grant references on table "public"."saved_perfumes" to "anon";

grant select on table "public"."saved_perfumes" to "anon";

grant trigger on table "public"."saved_perfumes" to "anon";

grant truncate on table "public"."saved_perfumes" to "anon";

grant update on table "public"."saved_perfumes" to "anon";

grant delete on table "public"."saved_perfumes" to "authenticated";

grant insert on table "public"."saved_perfumes" to "authenticated";

grant references on table "public"."saved_perfumes" to "authenticated";

grant select on table "public"."saved_perfumes" to "authenticated";

grant trigger on table "public"."saved_perfumes" to "authenticated";

grant truncate on table "public"."saved_perfumes" to "authenticated";

grant update on table "public"."saved_perfumes" to "authenticated";

grant delete on table "public"."saved_perfumes" to "service_role";

grant insert on table "public"."saved_perfumes" to "service_role";

grant references on table "public"."saved_perfumes" to "service_role";

grant select on table "public"."saved_perfumes" to "service_role";

grant trigger on table "public"."saved_perfumes" to "service_role";

grant truncate on table "public"."saved_perfumes" to "service_role";

grant update on table "public"."saved_perfumes" to "service_role";

grant delete on table "public"."scent_categories" to "anon";

grant insert on table "public"."scent_categories" to "anon";

grant references on table "public"."scent_categories" to "anon";

grant select on table "public"."scent_categories" to "anon";

grant trigger on table "public"."scent_categories" to "anon";

grant truncate on table "public"."scent_categories" to "anon";

grant update on table "public"."scent_categories" to "anon";

grant delete on table "public"."scent_categories" to "authenticated";

grant insert on table "public"."scent_categories" to "authenticated";

grant references on table "public"."scent_categories" to "authenticated";

grant select on table "public"."scent_categories" to "authenticated";

grant trigger on table "public"."scent_categories" to "authenticated";

grant truncate on table "public"."scent_categories" to "authenticated";

grant update on table "public"."scent_categories" to "authenticated";

grant delete on table "public"."scent_categories" to "service_role";

grant insert on table "public"."scent_categories" to "service_role";

grant references on table "public"."scent_categories" to "service_role";

grant select on table "public"."scent_categories" to "service_role";

grant trigger on table "public"."scent_categories" to "service_role";

grant truncate on table "public"."scent_categories" to "service_role";

grant update on table "public"."scent_categories" to "service_role";

grant delete on table "public"."scents" to "anon";

grant insert on table "public"."scents" to "anon";

grant references on table "public"."scents" to "anon";

grant select on table "public"."scents" to "anon";

grant trigger on table "public"."scents" to "anon";

grant truncate on table "public"."scents" to "anon";

grant update on table "public"."scents" to "anon";

grant delete on table "public"."scents" to "authenticated";

grant insert on table "public"."scents" to "authenticated";

grant references on table "public"."scents" to "authenticated";

grant select on table "public"."scents" to "authenticated";

grant trigger on table "public"."scents" to "authenticated";

grant truncate on table "public"."scents" to "authenticated";

grant update on table "public"."scents" to "authenticated";

grant delete on table "public"."scents" to "service_role";

grant insert on table "public"."scents" to "service_role";

grant references on table "public"."scents" to "service_role";

grant select on table "public"."scents" to "service_role";

grant trigger on table "public"."scents" to "service_role";

grant truncate on table "public"."scents" to "service_role";

grant update on table "public"."scents" to "service_role";

grant delete on table "public"."secondary_categories" to "anon";

grant insert on table "public"."secondary_categories" to "anon";

grant references on table "public"."secondary_categories" to "anon";

grant select on table "public"."secondary_categories" to "anon";

grant trigger on table "public"."secondary_categories" to "anon";

grant truncate on table "public"."secondary_categories" to "anon";

grant update on table "public"."secondary_categories" to "anon";

grant delete on table "public"."secondary_categories" to "authenticated";

grant insert on table "public"."secondary_categories" to "authenticated";

grant references on table "public"."secondary_categories" to "authenticated";

grant select on table "public"."secondary_categories" to "authenticated";

grant trigger on table "public"."secondary_categories" to "authenticated";

grant truncate on table "public"."secondary_categories" to "authenticated";

grant update on table "public"."secondary_categories" to "authenticated";

grant delete on table "public"."secondary_categories" to "service_role";

grant insert on table "public"."secondary_categories" to "service_role";

grant references on table "public"."secondary_categories" to "service_role";

grant select on table "public"."secondary_categories" to "service_role";

grant trigger on table "public"."secondary_categories" to "service_role";

grant truncate on table "public"."secondary_categories" to "service_role";

grant update on table "public"."secondary_categories" to "service_role";

grant delete on table "public"."user_preference_tests" to "anon";

grant insert on table "public"."user_preference_tests" to "anon";

grant references on table "public"."user_preference_tests" to "anon";

grant select on table "public"."user_preference_tests" to "anon";

grant trigger on table "public"."user_preference_tests" to "anon";

grant truncate on table "public"."user_preference_tests" to "anon";

grant update on table "public"."user_preference_tests" to "anon";

grant delete on table "public"."user_preference_tests" to "authenticated";

grant insert on table "public"."user_preference_tests" to "authenticated";

grant references on table "public"."user_preference_tests" to "authenticated";

grant select on table "public"."user_preference_tests" to "authenticated";

grant trigger on table "public"."user_preference_tests" to "authenticated";

grant truncate on table "public"."user_preference_tests" to "authenticated";

grant update on table "public"."user_preference_tests" to "authenticated";

grant delete on table "public"."user_preference_tests" to "service_role";

grant insert on table "public"."user_preference_tests" to "service_role";

grant references on table "public"."user_preference_tests" to "service_role";

grant select on table "public"."user_preference_tests" to "service_role";

grant trigger on table "public"."user_preference_tests" to "service_role";

grant truncate on table "public"."user_preference_tests" to "service_role";

grant update on table "public"."user_preference_tests" to "service_role";

grant delete on table "public"."user_test_additional_categories" to "anon";

grant insert on table "public"."user_test_additional_categories" to "anon";

grant references on table "public"."user_test_additional_categories" to "anon";

grant select on table "public"."user_test_additional_categories" to "anon";

grant trigger on table "public"."user_test_additional_categories" to "anon";

grant truncate on table "public"."user_test_additional_categories" to "anon";

grant update on table "public"."user_test_additional_categories" to "anon";

grant delete on table "public"."user_test_additional_categories" to "authenticated";

grant insert on table "public"."user_test_additional_categories" to "authenticated";

grant references on table "public"."user_test_additional_categories" to "authenticated";

grant select on table "public"."user_test_additional_categories" to "authenticated";

grant trigger on table "public"."user_test_additional_categories" to "authenticated";

grant truncate on table "public"."user_test_additional_categories" to "authenticated";

grant update on table "public"."user_test_additional_categories" to "authenticated";

grant delete on table "public"."user_test_additional_categories" to "service_role";

grant insert on table "public"."user_test_additional_categories" to "service_role";

grant references on table "public"."user_test_additional_categories" to "service_role";

grant select on table "public"."user_test_additional_categories" to "service_role";

grant trigger on table "public"."user_test_additional_categories" to "service_role";

grant truncate on table "public"."user_test_additional_categories" to "service_role";

grant update on table "public"."user_test_additional_categories" to "service_role";

grant delete on table "public"."user_test_main_choice" to "anon";

grant insert on table "public"."user_test_main_choice" to "anon";

grant references on table "public"."user_test_main_choice" to "anon";

grant select on table "public"."user_test_main_choice" to "anon";

grant trigger on table "public"."user_test_main_choice" to "anon";

grant truncate on table "public"."user_test_main_choice" to "anon";

grant update on table "public"."user_test_main_choice" to "anon";

grant delete on table "public"."user_test_main_choice" to "authenticated";

grant insert on table "public"."user_test_main_choice" to "authenticated";

grant references on table "public"."user_test_main_choice" to "authenticated";

grant select on table "public"."user_test_main_choice" to "authenticated";

grant trigger on table "public"."user_test_main_choice" to "authenticated";

grant truncate on table "public"."user_test_main_choice" to "authenticated";

grant update on table "public"."user_test_main_choice" to "authenticated";

grant delete on table "public"."user_test_main_choice" to "service_role";

grant insert on table "public"."user_test_main_choice" to "service_role";

grant references on table "public"."user_test_main_choice" to "service_role";

grant select on table "public"."user_test_main_choice" to "service_role";

grant trigger on table "public"."user_test_main_choice" to "service_role";

grant truncate on table "public"."user_test_main_choice" to "service_role";

grant update on table "public"."user_test_main_choice" to "service_role";

grant delete on table "public"."users" to "anon";

grant insert on table "public"."users" to "anon";

grant references on table "public"."users" to "anon";

grant select on table "public"."users" to "anon";

grant trigger on table "public"."users" to "anon";

grant truncate on table "public"."users" to "anon";

grant update on table "public"."users" to "anon";

grant delete on table "public"."users" to "authenticated";

grant insert on table "public"."users" to "authenticated";

grant references on table "public"."users" to "authenticated";

grant select on table "public"."users" to "authenticated";

grant trigger on table "public"."users" to "authenticated";

grant truncate on table "public"."users" to "authenticated";

grant update on table "public"."users" to "authenticated";

grant delete on table "public"."users" to "service_role";

grant insert on table "public"."users" to "service_role";

grant references on table "public"."users" to "service_role";

grant select on table "public"."users" to "service_role";

grant trigger on table "public"."users" to "service_role";

grant truncate on table "public"."users" to "service_role";

grant update on table "public"."users" to "service_role";


  create policy "perfume_categories_select"
  on "public"."perfume_categories"
  as permissive
  for select
  to anon, authenticated
using (true);



  create policy "perfume_notes_select"
  on "public"."perfume_notes"
  as permissive
  for select
  to anon
using (true);



  create policy "perfumes_select"
  on "public"."perfumes"
  as permissive
  for select
  to anon, authenticated
using (true);



  create policy "insert own history"
  on "public"."recommendation_history"
  as permissive
  for insert
  to authenticated
with check ((auth.uid() = user_id));



  create policy "select own history"
  on "public"."recommendation_history"
  as permissive
  for select
  to authenticated
using ((auth.uid() = user_id));



  create policy "saved_perfumes_delete"
  on "public"."saved_perfumes"
  as permissive
  for delete
  to authenticated
using ((auth.uid() = user_id));



  create policy "saved_perfumes_insert"
  on "public"."saved_perfumes"
  as permissive
  for insert
  to authenticated
with check ((auth.uid() = user_id));



  create policy "saved_perfumes_select"
  on "public"."saved_perfumes"
  as permissive
  for select
  to authenticated
using ((auth.uid() = user_id));



  create policy "scents_select"
  on "public"."scents"
  as permissive
  for select
  to anon
using (true);



  create policy "Allow insert for anyone"
  on "public"."user_preference_tests"
  as permissive
  for insert
  to public
with check (true);



