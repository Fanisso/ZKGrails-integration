<!DOCTYPE html>
<html>
<head>
    <meta name="layout" content="main"/>
    <title>Grails + ZK Integration</title>
</head>
<body>
    <div class="nav" role="navigation">
        <ul>
            <li><a class="home" href="${createLink(uri: '/')}"><g:message code="default.home.label"/></a></li>
            <li><g:link controller="home" action="index">Home</g:link></li>
            <li><a href="${createLink(uri: '/zkdemo.zul')}">ZK Demo</a></li>
            <li><a href="${createLink(uri: '/users.zul')}">Gerenciar Usuários</a></li>
        </ul>
    </div>
    <div id="content" role="main">
        <div class="container-fluid">
            <div class="row">
                <div class="col-md-12">
                    <h1>Bem-vindo à Integração Grails + ZK</h1>
                    <p>Esta é uma demonstração da integração entre o framework Grails e o ZK Framework.</p>
                    <p>Funcionalidades disponíveis:</p>
                    <ul>
                        <li><strong>ZK Demo:</strong> Uma página ZK simples com componentes interativos</li>
                        <li><strong>Gerenciar Usuários:</strong> Uma página ZK que integra com serviços e domínios do Grails</li>
                    </ul>
                    <p>Esta integração demonstra como usar ZK para criar interfaces ricas enquanto aproveita toda a infraestrutura do Grails.</p>
                </div>
            </div>
        </div>
    </div>
</body>
</html>

