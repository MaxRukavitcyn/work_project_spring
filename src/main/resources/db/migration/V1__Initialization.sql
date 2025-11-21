CREATE TABLE public.t_user (
    id int4 GENERATED ALWAYS AS IDENTITY( INCREMENT BY 1 MINVALUE 1 MAXVALUE 2147483647 START 1 CACHE 1 NO CYCLE) NOT NULL,
    user_name varchar(255),
    user_lastname varchar(255),
    login varchar(255),
    sub varchar(255),
    "email" varchar(255),
    subsystems _int4,
    session_id varchar(255),

    CONSTRAINT t_user_pk PRIMARY KEY (id)
);

CREATE TABLE public.t_post (
    id int4 GENERATED ALWAYS AS IDENTITY( INCREMENT BY 1 MINVALUE 1 MAXVALUE 2147483647 START 1 CACHE 1 NO CYCLE) NOT NULL,
    user_id varchar(255),
    title varchar(255),
    body varchar(255),
    interviewers _int4,

    CONSTRAINT t_post_pk PRIMARY KEY (id)
);
