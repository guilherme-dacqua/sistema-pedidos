--
-- PostgreSQL database dump
--

\restrict Rud0ssQK6xCVbR7mtXydHdDhoDJ5gEyrh3L83Zh4MZXZaqT9rwq7AOcuIHoJYZs

-- Dumped from database version 18.6
-- Dumped by pg_dump version 18.6

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: classe; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.classe (
    id_classe integer NOT NULL,
    classe character varying(50) NOT NULL
);


ALTER TABLE public.classe OWNER TO postgres;

--
-- Name: classe_id_classe_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.classe_id_classe_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.classe_id_classe_seq OWNER TO postgres;

--
-- Name: classe_id_classe_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.classe_id_classe_seq OWNED BY public.classe.id_classe;


--
-- Name: cliente; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.cliente (
    cpf character varying(14) NOT NULL,
    nome character varying(100) NOT NULL,
    data_nascimento date,
    cidade character varying(60),
    uf character varying(2)
);


ALTER TABLE public.cliente OWNER TO postgres;

--
-- Name: pedido; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.pedido (
    numero_pedido integer NOT NULL,
    data_pedido date NOT NULL,
    descricao character varying(100),
    finalizado boolean NOT NULL,
    id_cliente character varying NOT NULL
);


ALTER TABLE public.pedido OWNER TO postgres;

--
-- Name: pedido_numero_pedido_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.pedido_numero_pedido_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.pedido_numero_pedido_seq OWNER TO postgres;

--
-- Name: pedido_numero_pedido_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.pedido_numero_pedido_seq OWNED BY public.pedido.numero_pedido;


--
-- Name: produto; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.produto (
    id_produto integer NOT NULL,
    nome_produto character varying(40) NOT NULL,
    preco_venda numeric(10,2) NOT NULL,
    quant_estoque integer DEFAULT 0 NOT NULL,
    id_classe integer NOT NULL
);


ALTER TABLE public.produto OWNER TO postgres;

--
-- Name: produto_id_produto_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.produto_id_produto_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.produto_id_produto_seq OWNER TO postgres;

--
-- Name: produto_id_produto_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.produto_id_produto_seq OWNED BY public.produto.id_produto;


--
-- Name: tem_item; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.tem_item (
    preco numeric(10,2) NOT NULL,
    quant integer NOT NULL,
    id_produto integer NOT NULL,
    numero_pedido integer NOT NULL
);


ALTER TABLE public.tem_item OWNER TO postgres;

--
-- Name: usuario; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.usuario (
    nome character varying(100),
    username character varying(100) NOT NULL,
    password integer NOT NULL,
    taglist character varying(50) CONSTRAINT "usuario_tagList_not_null" NOT NULL
);


ALTER TABLE public.usuario OWNER TO postgres;

--
-- Name: classe id_classe; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.classe ALTER COLUMN id_classe SET DEFAULT nextval('public.classe_id_classe_seq'::regclass);


--
-- Name: pedido numero_pedido; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pedido ALTER COLUMN numero_pedido SET DEFAULT nextval('public.pedido_numero_pedido_seq'::regclass);


--
-- Name: produto id_produto; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.produto ALTER COLUMN id_produto SET DEFAULT nextval('public.produto_id_produto_seq'::regclass);


--
-- Name: classe classe_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.classe
    ADD CONSTRAINT classe_pkey PRIMARY KEY (id_classe);


--
-- Name: cliente cliente_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cliente
    ADD CONSTRAINT cliente_pkey PRIMARY KEY (cpf);


--
-- Name: pedido pedido_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pedido
    ADD CONSTRAINT pedido_pkey PRIMARY KEY (numero_pedido);


--
-- Name: produto produto_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.produto
    ADD CONSTRAINT produto_pkey PRIMARY KEY (id_produto);


--
-- Name: tem_item tem_item_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tem_item
    ADD CONSTRAINT tem_item_pkey PRIMARY KEY (id_produto, numero_pedido);


--
-- Name: usuario usuario_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuario
    ADD CONSTRAINT usuario_pkey PRIMARY KEY (username);


--
-- Name: pedido pedido_id_cliente_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pedido
    ADD CONSTRAINT pedido_id_cliente_fkey FOREIGN KEY (id_cliente) REFERENCES public.cliente(cpf);


--
-- Name: produto produto_id_classe_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.produto
    ADD CONSTRAINT produto_id_classe_fkey FOREIGN KEY (id_classe) REFERENCES public.classe(id_classe);


--
-- Name: tem_item tem_item_id_produto_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tem_item
    ADD CONSTRAINT tem_item_id_produto_fkey FOREIGN KEY (id_produto) REFERENCES public.produto(id_produto);


--
-- Name: tem_item tem_item_numero_pedido_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tem_item
    ADD CONSTRAINT tem_item_numero_pedido_fkey FOREIGN KEY (numero_pedido) REFERENCES public.pedido(numero_pedido);


--
-- PostgreSQL database dump complete
--

\unrestrict Rud0ssQK6xCVbR7mtXydHdDhoDJ5gEyrh3L83Zh4MZXZaqT9rwq7AOcuIHoJYZs

