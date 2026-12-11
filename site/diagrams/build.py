#!/usr/bin/env python3
"""Genera los JSON de archify (uno por diagrama e idioma) a partir de un solo origen ES/EN."""
import json, os, sys

HERE = os.path.dirname(os.path.abspath(__file__))
LANGS = ('es', 'en')


def meta(title, slug, lang, **extra):
    m = {"title": title, "locale": lang, "output": f"public/diagrams/{slug}.{lang}.html",
         "quality_profile": "showcase"}
    m.update(extra)
    return m


def tree(slug, lang, title, nodes, direction="right"):
    return {"schema_version": 1, "diagram_type": "tree",
            "meta": meta(title, slug, lang),
            "layout": {"direction": direction},
            "nodes": nodes}


def pick(d, lang):
    return d[0] if lang == 'es' else d[1]


# ---------------------------------------------------------------- web-architecture
def web_architecture(lang):
    L = lambda es, en: pick((es, en), lang)
    return {"schema_version": 1, "diagram_type": "architecture",
            "meta": meta(L("Arquitectura de una aplicación web", "Web application architecture"), "web-architecture", lang),
            "components": [
                {"id": "user", "type": "external", "label": L("Usuario", "User"), "sublabel": L("navegador", "browser"), "pos": [40, 40], "size": [130, 60]},
                {"id": "front", "type": "frontend", "label": "Frontend", "sublabel": "HTML · CSS · JS", "pos": [250, 40], "size": [130, 60]},
                {"id": "back", "type": "backend", "label": "Backend", "sublabel": L("lógica + servidor web", "logic + web server"), "pos": [460, 40], "size": [150, 60]},
                {"id": "db", "type": "database", "label": L("Base de datos", "Database"), "sublabel": "MySQL · PostgreSQL · MongoDB", "pos": [690, 40], "size": [190, 60]},
                {"id": "fs", "type": "database", "label": L("Sistema de archivos", "File system"), "sublabel": L("archivos del servidor", "server files"), "pos": [460, 190], "size": [150, 60]},
            ],
            "connections": [
                {"id": "u-f", "from": "user", "to": "front", "label": "HTTP", "variant": "emphasis"},
                {"id": "f-b", "from": "front", "to": "back", "label": L("petición", "request")},
                {"id": "b-d", "from": "back", "to": "db", "label": L("consulta", "query")},
                {"id": "b-fs", "from": "back", "to": "fs", "label": L("lee/escribe", "read/write"), "variant": "dashed", "fromSide": "bottom", "toSide": "top"},
            ],
            "cards": [
                {"dot": "cyan", "title": "Frontend", "items": [L("Lo que el usuario ve e interactúa", "What the user sees and interacts with"), L("Recolecta datos y muestra resultados", "Collects data and shows results")]},
                {"dot": "emerald", "title": "Backend", "items": [L("Lógica de la aplicación (PHP, JS, Python, Java)", "Application logic (PHP, JS, Python, Java)"), L("Servidor web, archivos y bases de datos", "Web server, files and databases")]},
            ]}


# ---------------------------------------------------------------- defense-layers (tree)
def defense_layers(lang):
    L = lambda es, en: pick((es, en), lang)
    n = [{"id": "root", "label": L("Defensa en profundidad", "Defense in depth"), "sublabel": L("Capas concéntricas alrededor de los activos críticos", "Concentric layers around critical assets")}]
    layers = [
        ("data", ("Data Security", "Data Security"), [("PKI · IAM", "PKI · IAM"), ("Clasificación de datos", "Data classification"), ("Cifrado · DLP", "Encryption · DLP")]),
        ("app", ("Application Security", "Application Security"), [("SAST / revisión de código", "SAST / code review"), ("DAST", "DAST"), ("WAF", "WAF")]),
        ("endpoint", ("Endpoint Security", "Endpoint Security"), [("Host IDS/IPS", "Host IDS/IPS"), ("Antimalware", "Antimalware"), ("Gestión de parches", "Patch management")]),
        ("network", ("Network Security", "Network Security"), [("NAC", "NAC"), ("IDS/IPS empresarial", "Enterprise IDS/IPS"), ("Seguridad inalámbrica", "Wireless security")]),
        ("perimeter", ("Perimeter Security", "Perimeter Security"), [("Firewall perimetral", "Perimeter firewall"), ("DMZ", "DMZ"), ("Honeypots", "Honeypots")]),
    ]
    for lid, name, items in layers:
        n.append({"id": lid, "parent": "root", "label": pick(name, lang)})
        for i, it in enumerate(items):
            n.append({"id": f"{lid}{i}", "parent": lid, "label": pick(it, lang)})
    return tree("defense-layers", lang, L("Capas de la defensa en profundidad", "Defense-in-depth layers"), n)


# ---------------------------------------------------------------- breach-lifecycle (timeline)
def breach_lifecycle(lang):
    L = lambda es, en: pick((es, en), lang)
    return {"schema_version": 1, "diagram_type": "timeline",
            "meta": meta(L("Ciclo de vida de una brecha (promedio 2026)", "Breach lifecycle (2026 average)"), "breach-lifecycle", lang,
                         subtitle=L("Fechas hipotéticas; los 183 y 64 días son los promedios del informe IBM 2026.", "Hypothetical dates; the 183 and 64 days are the IBM 2026 report averages."),
                         evidence="illustrative", timezone="UTC"),
            "lanes": [{"id": "attacker", "label": L("Atacante", "Attacker")}, {"id": "defense", "label": L("Defensa", "Defense")}],
            "events": [
                {"id": "start", "at": "2026-01-01T00:00:00+00:00", "title": L("La brecha ocurre", "Breach occurs"), "detail": L("Día 0: el atacante accede sin ser detectado.", "Day 0: the attacker gets in undetected."), "lane": "attacker", "kind": "alert"},
                {"id": "identified", "at": "2026-07-03T00:00:00+00:00", "title": L("Brecha identificada", "Breach identified"), "detail": L("Día 183: MTTI, tiempo medio para identificar.", "Day 183: MTTI, mean time to identify."), "lane": "defense", "kind": "action"},
                {"id": "contained", "at": "2026-09-05T00:00:00+00:00", "title": L("Brecha contenida", "Breach contained"), "detail": L("Día 247: 64 días más (MTTC) y se cierra el ciclo.", "Day 247: 64 more days (MTTC) and the lifecycle closes."), "lane": "defense", "kind": "recovery"},
            ]}


# ---------------------------------------------------------------- rosi-calculation (dataflow)
def rosi(lang):
    L = lambda es, en: pick((es, en), lang)
    return {"schema_version": 1, "diagram_type": "dataflow",
            "meta": meta(L("Cálculo del ROSI", "ROSI calculation"), "rosi-calculation", lang),
            "stages": [{"label": L("Activo", "Asset")}, {"label": L("Por evento", "Per event")}, {"label": L("Anual", "Annual")}, {"label": L("Ahorro", "Savings")}, {"label": L("Retorno", "Return")}],
            "nodes": [
                {"id": "av", "type": "external", "label": "AV", "sublabel": L("valor del activo", "asset value"), "stage": 0, "row": 0},
                {"id": "ef", "type": "external", "label": "EF", "sublabel": L("factor de exposición", "exposure factor"), "stage": 0, "row": 1},
                {"id": "sle", "type": "backend", "label": "SLE", "sublabel": "AV × EF", "stage": 1, "row": 0},
                {"id": "aro", "type": "external", "label": "ARO", "sublabel": L("frecuencia anual", "yearly frequency"), "stage": 1, "row": 1},
                {"id": "ale", "type": "backend", "label": "ALE", "sublabel": "SLE × ARO", "stage": 2, "row": 0},
                {"id": "mf", "type": "external", "label": L("Mitigación", "Mitigation"), "sublabel": L("factor de mitigación", "mitigation factor"), "stage": 2, "row": 1},
                {"id": "sav", "type": "backend", "label": L("Ahorro", "Savings"), "sublabel": L("ALE × mitigación − costo", "ALE × mitigation − cost"), "stage": 3, "row": 0},
                {"id": "cost", "type": "external", "label": L("Costo", "Cost"), "sublabel": L("de la solución", "of the solution"), "stage": 3, "row": 1},
                {"id": "rosi", "type": "security", "label": "ROSI", "sublabel": L("ahorro ÷ costo", "savings ÷ cost"), "stage": 4, "row": 0, "tag": "> 0"},
            ],
            "flows": [
                {"id": "av-sle", "from": "av", "to": "sle", "label": L("valor", "value"), "variant": "emphasis"},
                {"id": "ef-sle", "from": "ef", "to": "sle", "label": "%"},
                {"id": "sle-ale", "from": "sle", "to": "ale", "label": L("pérdida", "loss"), "variant": "emphasis"},
                {"id": "aro-ale", "from": "aro", "to": "ale", "label": L("veces/año", "times/yr")},
                {"id": "ale-sav", "from": "ale", "to": "sav", "label": "ALE", "variant": "emphasis"},
                {"id": "mf-sav", "from": "mf", "to": "sav", "label": "%"},
                {"id": "cost-sav", "from": "cost", "to": "sav", "label": "−"},
                {"id": "sav-rosi", "from": "sav", "to": "rosi", "label": L("ahorro", "savings"), "variant": "emphasis"},
                {"id": "cost-rosi", "from": "cost", "to": "rosi", "label": "÷"},
            ]}


# ---------------------------------------------------------------- workflows
def workflow(slug, lang, title, lanes, nodes, edges, main, **extra):
    return {"schema_version": 2, "diagram_type": "workflow", "meta": meta(title, slug, lang),
            "lanes": lanes, "mainPath": main, "nodes": nodes, "edges": edges, **extra}


def ssdlc(lang):
    L = lambda es, en: pick((es, en), lang)
    lanes = [{"id": "sdlc", "label": L("Fases del SDLC", "SDLC phases")}, {"id": "sec", "label": L("Controles de seguridad", "Security controls")}]
    ph = [("an", L("Análisis", "Analysis")), ("de", L("Diseño", "Design")), ("dv", L("Desarrollo", "Development")), ("te", L("Pruebas", "Testing")), ("op", L("Operaciones", "Operations"))]
    nodes = [{"id": i, "lane": "sdlc", "col": c, "type": "backend", "label": t} for c, (i, t) in enumerate(ph)]
    ctl = [("c_an", 0, L("Requerimientos de seguridad", "Security requirements")), ("c_de", 1, L("Diseño seguro", "Secure design")),
           ("c_dv", 2, L("Análisis de código seguro", "Secure code analysis")), ("c_te", 3, L("Pentesting · DAST · SAST", "Pentesting · DAST · SAST"))]
    nodes += [{"id": i, "lane": "sec", "col": c, "type": "security", "label": t} for i, c, t in ctl]
    edges = [{"id": f"m{k}", "from": ph[k][0], "to": ph[k + 1][0], "variant": "emphasis"} for k in range(4)]
    edges += [{"id": f"s{k}", "from": ph[k][0], "to": ctl[k][0], "variant": "security", "role": "branch"} for k in range(4)]
    return workflow("ssdlc-phases", lang, L("SSDLC: seguridad en cada fase", "SSDLC: security in every phase"), lanes, nodes, edges, [p[0] for p in ph])


def devsecops(lang):
    L = lambda es, en: pick((es, en), lang)
    lanes = [{"id": "a", "label": L("Desarrollo y entrega", "Build and deliver")}, {"id": "b", "label": L("Operación y mejora", "Operate and improve")}]
    st = [("plan", "Plan", L("deuda técnica, amenazas", "tech debt, threats")), ("create", "Create", L("plugins en el IDE", "IDE plugins")),
          ("verify", "Verify", "SAST · DAST · IAST · SCA"), ("preprod", "Preprod", "Chaos Monkey · fuzzing"), ("release", "Release", L("firma de software", "software signing")),
          ("prevent", "Prevent", L("firmas e integridad", "signatures, integrity")), ("detect", "Detect", "RASP · UEBA · pentest"), ("respond", "Respond", "WAF · RASP"),
          ("predict", "Predict", "STIX/TAXII"), ("adapt", "Adapt", L("deuda técnica, respuesta", "tech debt, response"))]
    nodes = []
    for k, (i, t, s) in enumerate(st):
        lane, col = ("a", k) if k < 5 else ("b", k - 5)
        nodes.append({"id": i, "lane": lane, "col": col, "type": "security" if k in (2, 5, 6, 7) else "backend", "label": f"{k+1}. {t}", "sublabel": s})
    edges = [{"id": f"e{k}", "from": st[k][0], "to": st[k + 1][0], "variant": "emphasis"} for k in range(4)]
    edges.append({"id": "e4", "from": "release", "to": "prevent", "label": L("a producción", "to production"), "variant": "emphasis", "role": "return"})
    edges += [{"id": f"e{k}", "from": st[k][0], "to": st[k + 1][0], "variant": "emphasis"} for k in range(5, 9)]
    edges.append({"id": "loop", "from": "adapt", "to": "plan", "label": L("mejora continua", "continuous improvement"), "variant": "dashed", "role": "return"})
    return workflow("devsecops-toolchain", lang, L("DevSecOps Toolchain: 10 etapas", "DevSecOps Toolchain: 10 stages"), lanes, nodes, edges, [s[0] for s in st[:5]])


def risk(lang):
    L = lambda es, en: pick((es, en), lang)
    lanes = [{"id": "data", "label": L("Datos", "Inputs")}, {"id": "eval", "label": L("Evaluación", "Assessment")}, {"id": "treat", "label": L("Tratamiento", "Treatment")}]
    nodes = [
        {"id": "p", "lane": "data", "col": 0, "type": "external", "label": L("Probabilidad", "Probability"), "sublabel": L("de la amenaza", "of the threat")},
        {"id": "i", "lane": "data", "col": 2, "type": "external", "label": "Impacto" if lang == 'es' else "Impact", "sublabel": L("del daño", "of the damage")},
        {"id": "r", "lane": "eval", "col": 1, "type": "security", "label": L("Riesgo", "Risk"), "sublabel": L("probabilidad × impacto", "probability × impact")},
        {"id": "acc", "lane": "treat", "col": 0, "type": "backend", "label": L("Aceptar", "Accept"), "sublabel": L("riesgo bajo", "low risk")},
        {"id": "mit", "lane": "treat", "col": 1, "type": "backend", "label": L("Mitigar", "Mitigate"), "sublabel": L("controles", "controls")},
        {"id": "tra", "lane": "treat", "col": 2, "type": "backend", "label": L("Transferir", "Transfer"), "sublabel": L("seguros, terceros", "insurance, third parties")},
        {"id": "avo", "lane": "treat", "col": 3, "type": "backend", "label": L("Evitar", "Avoid"), "sublabel": L("eliminar exposición", "remove exposure")},
    ]
    edges = [{"id": "pr", "from": "p", "to": "r", "variant": "emphasis"}, {"id": "ir", "from": "i", "to": "r", "variant": "emphasis"}] + \
            [{"id": f"t{k}", "from": "r", "to": k, "variant": "security" if k == "mit" else "default"} for k in ("acc", "mit", "tra", "avo")]
    return workflow("risk-treatment", lang, L("Tratamiento del riesgo", "Risk treatment"), lanes, nodes, edges, ["p", "r", "mit"])


# ---------------------------------------------------------------- trees
def samm(lang):
    L = lambda es, en: pick((es, en), lang)
    n = [{"id": "root", "label": "OWASP SAMM", "sublabel": L("5 funciones · 15 prácticas", "5 functions · 15 practices")}]
    fn = [("gov", L("Governance", "Governance"), ["Strategy & Metrics", "Policy & Compliance", "Education & Guidance"]),
          ("des", "Design", ["Threat Assessment", "Security Requirements", "Secure Architecture"]),
          ("imp", "Implementation", ["Secure Build", "Secure Deployment", "Defect Management"]),
          ("ver", "Verification", ["Architecture Assessment", "Requirements-driven Testing", "Security Testing"]),
          ("ops", "Operations", ["Incident Management", "Environment Management", "Operational Management"])]
    for fid, name, ps in fn:
        n.append({"id": fid, "parent": "root", "label": name})
        for k, p in enumerate(ps):
            n.append({"id": f"{fid}{k}", "parent": fid, "label": p})
    return tree("samm-structure", lang, L("OWASP SAMM: funciones y prácticas", "OWASP SAMM: functions and practices"), n)


def sdl(lang):
    L = lambda es, en: pick((es, en), lang)
    n = [{"id": "root", "label": "Microsoft SDL", "sublabel": L("7 fases · 16 procedimientos", "7 phases · 16 practices")}]
    ph = [
        ("f1", L("1. Entrenamiento", "1. Training"), [(1, L("Requisitos de formación", "Training requirements"))]),
        ("f2", L("2. Requerimientos", "2. Requirements"), [(2, L("Requisitos de seguridad", "Security requirements")), (3, L("Umbrales de calidad", "Quality gates and bug bars")), (4, L("Evaluación de riesgos (SRA/PRA)", "Risk assessment (SRA/PRA)"))]),
        ("f3", L("3. Diseño", "3. Design"), [(5, L("Requisitos de diseño", "Design requirements")), (6, L("Reducción de superficie de ataque", "Attack surface reduction")), (7, L("Modelado de amenazas (STRIDE)", "Threat modeling (STRIDE)"))]),
        ("f4", L("4. Implementación", "4. Implementation"), [(8, L("Herramientas aprobadas", "Approved tools")), (9, L("Prohibir funciones no seguras", "Deprecate unsafe functions")), (10, L("Análisis estático", "Static analysis"))]),
        ("f5", L("5. Verificación", "5. Verification"), [(11, L("Análisis dinámico", "Dynamic analysis")), (12, "Fuzz testing"), (13, L("Revisión de modelos y superficie", "Review of models and surface"))]),
        ("f6", L("6. Lanzamiento", "6. Release"), [(14, L("Plan de respuesta a incidentes", "Incident response plan")), (15, L("Revisión de seguridad final", "Final security review")), (16, L("Lanzamiento o archivado", "Release or archive"))]),
        ("f7", L("7. Respuesta", "7. Response"), []),
    ]
    for fid, name, ps in ph:
        node = {"id": fid, "parent": "root", "label": name}
        if not ps:
            node["sublabel"] = L("Ejecutar el plan de respuesta", "Run the response plan")
        n.append(node)
        for num, t in ps:
            n.append({"id": f"p{num}", "parent": fid, "label": t, "sublabel": L(f"Procedimiento {num}", f"Practice {num}")})
    return tree("microsoft-sdl", lang, L("Microsoft SDL: fases y procedimientos", "Microsoft SDL: phases and practices"), n)


def asvs(lang):
    L = lambda es, en: pick((es, en), lang)
    n = [{"id": "root", "label": "OWASP ASVS 5.0.0", "sublabel": L("Mayo 2025", "May 2025")},
         {"id": "chap", "parent": "root", "label": L("17 capítulos", "17 chapters"), "sublabel": L("objetivos de control", "control objectives")},
         {"id": "lvl", "parent": "root", "label": L("3 niveles", "3 levels"), "sublabel": L("de verificación", "of verification")}]
    chs = ["Encoding and Sanitization", "Validation and Business Logic", "Web Frontend Security", "API and Web Service", "File Handling", "Authentication",
           "Session Management", "Authorization", "Self-contained Tokens", "OAuth and OIDC", "Cryptography", "Secure Communication", "Configuration",
           "Data Protection", "Secure Coding and Architecture", "Security Logging and Error Handling", "WebRTC"]
    for k, c in enumerate(chs, 1):
        n.append({"id": f"v{k}", "parent": "chap", "label": f"V{k}", "sublabel": c})
    n += [{"id": "l1", "parent": "lvl", "label": "L1", "sublabel": L("~20 %: primera defensa", "~20%: first defense")},
          {"id": "l2", "parent": "lvl", "label": "L2", "sublabel": L("~70 %: recomendado", "~70%: recommended")},
          {"id": "l3", "parent": "lvl", "label": "L3", "sublabel": L("100 %: aplicaciones críticas", "100%: critical applications")}]
    return tree("asvs-structure", lang, L("Estructura de ASVS 5.0.0", "ASVS 5.0.0 structure"), n)


BUILDERS = [web_architecture, defense_layers, breach_lifecycle, rosi, ssdlc, devsecops, risk, samm, sdl, asvs]
SLUGS = ["web-architecture", "defense-layers", "breach-lifecycle", "rosi-calculation", "ssdlc-phases", "devsecops-toolchain", "risk-treatment", "samm-structure", "microsoft-sdl", "asvs-structure"]

if __name__ == '__main__':
    only = set(sys.argv[1:])
    for slug, fn in zip(SLUGS, BUILDERS):
        if only and slug not in only:
            continue
        for lang in LANGS:
            d = os.path.join(HERE, slug)
            os.makedirs(d, exist_ok=True)
            with open(os.path.join(d, f'{lang}.json'), 'w') as f:
                json.dump(fn(lang), f, ensure_ascii=False, indent=2)
    print('ok')
