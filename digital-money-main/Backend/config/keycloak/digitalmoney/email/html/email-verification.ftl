<html>
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width,initial-scale=1">
	<meta name="x-apple-disable-message-reformatting">
	<title></title>
	<!--[if mso]>
	<noscript>
		<xml>
			<o:OfficeDocumentSettings>
				<o:PixelsPerInch>96</o:PixelsPerInch>
			</o:OfficeDocumentSettings>
		</xml>
	</noscript>
	<![endif]-->
	<style>
		table, td, div, h1, p {font-family: Arial, sans-serif;}
	</style>
</head>
<body style="margin:0;padding:0;">
	<table role="presentation" style="width:100%;border-collapse:collapse;border:0;border-spacing:0;background:#ffffff;">
        <tr>
            <td align="left" style="padding:15px 15px;background:#C1FD35;">
                <img src="https://digital-money-bucket.s3.amazonaws.com/images/logo.png" 
                    alt="Logo Company" 
                    class="image_header" 
                    title="Logo Company"
                    width="243"
                    height="42">
            </td>
        </tr>
        <tr>
            <td style="height: 400px;" align="center">
                <p class="meeting" style="
                font-weight: bold; 
                font-size: 24px;
                margin: 50px auto 20px auto;">
                    Hola, <span class="subject">${kcSanitize(msg("emailUsername", user.getFirstName()))?no_esc}</span></p>
                <div class="text_body" style="
                width: 50%;
                font-size: 20px;
                margin: 50px auto;">
                    <p style="margin: 5px auto;">Bienvenido a Digital Money</p>
                    <p style="margin: 5px auto;">Donde hacés más con tu dinero, solamente queda activar tu cuenta</p>
                </div>
                <a class="btn_active_account" 
                href="http://localhost:9091/users/verify-email?code=${kcSanitize(msg("linkActivateAccount", link))?no_esc}"
                style="
                display: block;
                margin: 0px auto 0px auto;
                background-color: #C1FD35; 
                font-weight: bold;
                font-size: 18px;
                cursor: pointer;
                color: black; 
                width: 200px;
                text-decoration: none;
                border-radius: 10px;
                padding: 10px 0px;">
                    Activar Cuenta</a>
                <div style="margin: 50px auto;">
                    <p style="margin: 8px auto; font-size: small;">Si tienes problemas, copia este <a href="${kcSanitize(msg("linkActivateAccount", link))?no_esc}">link</a> en tu navegador</p>
                    <p style="margin: 8px auto; font-size: small;">Tu link de activación solo será valido por <a href="">${kcSanitize(msg("linkExpiration", linkExpiration))?no_esc}</a> minutos</p>
                </div>
            </td>
        </tr>
        <tr>
            <td>
                <div class="card_footer" style="
                background-color: black; 
                color: #FFF; 
                text-align: center; 
                font-size: 14px;
                padding: 10px 0px;">
                    <p class="text_footer" style="margin: 0px 0px;">Al dar click aceptas nuestros Terminos y Condiciones</p>
                    <p class="text_footer" style="margin: 5px 0px 0px 0px;">© Digital Money House</p>
                </div>
            </td>
        </tr>
	</table>
</body>
</html>