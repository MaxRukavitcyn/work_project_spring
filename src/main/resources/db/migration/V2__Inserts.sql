INSERT INTO public.t_user (user_name, user_lastname, login, sub, "email", subsystems, session_id) VALUES
    ('Ivan Ivanov', 'Ivanov', 'kudzip', null, 'test@test.ru', null, null);

INSERT INTO public.t_post (user_id, title, body, interviewers) VALUES
    (2, 'hello', 'hello world', '{1,2,3}');