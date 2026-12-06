<%@page contentType="text/html" pageEncoding="UTF-8"%>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo2.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo3.css">
<style>
    .auth-wrapper { min-height: 78vh; display: flex; align-items: center; justify-content: center; padding: 32px 16px; }
    .auth-card { width: 100%; max-width: 440px; padding: 32px; background: #fff; border-radius: 14px; box-shadow: 0 8px 30px rgba(0,0,0,.12); }
    .auth-card h1 { margin: 0 0 8px; text-align: center; }
    .auth-sub { margin: 0 0 24px; text-align: center; color: #666; }
    .auth-card .form-group { margin-bottom: 18px; }
    .auth-card label { display: block; margin-bottom: 6px; }
    .auth-card input { box-sizing: border-box; width: 100%; padding: 11px 12px; border: 1px solid #ccc; border-radius: 7px; }
    .auth-card .btn-salvar { width: 100%; padding: 12px; cursor: pointer; }
    .auth-links { display: flex; justify-content: space-between; gap: 12px; flex-wrap: wrap; margin-top: 20px; }
    .auth-msg { margin: 12px 0; padding: 10px 12px; border-radius: 7px; }
    .auth-info { background: #e8f1ff; color: #174a83; }
    .auth-ok { background: #e8f7ed; color: #176b35; }
    .auth-erro { background: #fdecec; color: #9b1c1c; }
    .footer { text-align: center; padding: 18px; }
</style>
