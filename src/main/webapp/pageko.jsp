<%@page import="rc.soop.action.Constant"%>
<!DOCTYPE html>
<!--[if IE 8]> <html lang="en" class="ie8 no-js"> <![endif]-->
<!--[if IE 9]> <html lang="en" class="ie9 no-js"> <![endif]-->
<!--[if !IE]><!-->
<html lang="en">
    <!--<![endif]-->
    <!-- BEGIN HEAD -->

    <head>
        <meta charset="utf-8" />
        <title><%=Constant.nomevisual%></title>
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta content="width=device-width, initial-scale=1" name="viewport" />
        <meta content="" name="description" />
        <meta content="" name="author" />

        <!-- BOOTSTRAP COMUNI E FONT TITILLIUM WEB -->
        <link rel="stylesheet" href="Bootstrap2024/assets/css/bootstrap-italia.min.css"/>
        <link rel="stylesheet" href="Bootstrap2024/assets/css/global.css"/>
        <link rel="stylesheet" href="Bootstrap2024/assets/css/ita.min.css"/>
        <link href='https://fonts.googleapis.com/css?family=Titillium+Web' rel='stylesheet'>
    <!-- END HEAD -->

    <% String err = request.getParameter("err");
        if (err == null) {
            err = "-1";
        }
    %>

    <body class="text-center">
        <br>
        <div class="container" style="min-height: 50%">
            <div class="col">
                <div class="row">
                    <div class="container">
                        <center>
<!--                            <img src="assets/soop/img/logo_blue_1.png" alt="logo" style="max-width: 100%; height: 150px;"/>-->
                        </center>
                    </div>
                </div>
                <hr>
                <div class="row">
                    <div class="container">
                        <svg class="icon-lg icon-danger"><use href="Bootstrap2024/assets/svg/sprites.svg#it-close-big" xlink:href="Bootstrap2024/assets/svg/sprites.svg#it-close-big"></use></svg>
                        <h3 class="text"><b class="text-danger">Errore.</b> 
                            <%if (err.equals("3")) {%>                     
                            Hai gi� eliminato la domanda di partecipazione.                  
                            <%} else if (err.equals("3A")) { %>    
                            Il bando � scaduto.
                            <%} else if (err.equals("FT")) { %>
                            <div class="container">
                                <svg class="icon icon-danger"><use href="Bootstrap2024/assets/svg/sprites.svg#it-clock" xlink:href="Bootstrap2024/assets/svg/sprites.svg#it-clock"></use></svg>
                                Lei ha inviato la domanda oltre i termini previsti dal bando, pertanto la stessa non verr� presa in considerazione.
                            </div>
                            <%} else if (err.equals("2A")) { %>          
                            La domanda non pu� essere eliminata in quanto in fase di istruttoria.
                            <%}%>
                        </h3>
                    </div>
                    <hr>
                    <div class="row">
                        <p class="pull-right">
                            <button onclick="return history.back();" class="btn btn-primary"><i class="fa fa-arrow-left"></i> Indietro </button>
                            <button onclick="self.close();" class="btn btn-danger" id="clbtn"><i class="fa fa-times"></i> Chiudi </button>
                        </p>
                    </div>
                </div>
            </div>


            <!--[if lt IE 9]>
    <script src="</script>
    <script src="</script> 
    <![endif]-->
            <!-- BEGIN CORE PLUGINS -->
            <script src="</script>
            <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js
        <script src='assets/soop/js/utility.js'></script>" type="text/javascript"></script>
            <script src="</script>
            <script src="</script>
            <script src="</script>
            <script src="</script>
            <script src="</script>
            <!-- END CORE PLUGINS -->
            <!-- BEGIN THEME GLOBAL SCRIPTS -->
            <!-- END THEME GLOBAL SCRIPTS -->
            <!-- BEGIN THEME LAYOUT SCRIPTS -->
            <!-- END THEME LAYOUT SCRIPTS -->
    </body>

</html>