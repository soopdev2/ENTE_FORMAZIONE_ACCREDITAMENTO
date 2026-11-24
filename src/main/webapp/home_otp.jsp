<%@page import="rc.soop.action.Label"%>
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

    <body class=" login" onload="sel();" style="background-image: url(assets/pages/img/bg-3.jpg);">
        <!-- BEGIN LOGO -->
        <%@include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp" %>


        <!--        <div class="logo">
                    <img src="assets/soop/img/l2-EU.jpg" alt="" height="54px"/>
                    <img src="assets/soop/img/l3-ML.jpg" alt="" height="54px"/>
                    <img src="assets/soop/img/l7-AN.png" alt="" height="54px"/>
                    <img src="assets/soop/img/l6-GO.jpg" alt="" height="54px"/>
                </div>-->
        <!-- END LOGO -->

        <nav class="navbar navbar-expand-lg has-megamenu" aria-label="Menu principale">
            <button type="button" aria-label="Mostra o nascondi il menu" class="custom-navbar-toggler" aria-controls="menu" aria-expanded="false" data-bs-toggle="navbarcollapsible" data-bs-target="#navbar-E">
                <span>
                    <svg role="img" class="icon"><use href="Bootstrap2024/assets/svg/sprites.svg#it-burger"></use></svg>
                </span>
            </button>
            <div class="navbar-collapsable" id="navbar-E">
                <div class="overlay fade"></div>
                <div class="close-div">
                    <button type="button" aria-label="Chiudi il menu" class="btn close-menu">
                        <span><svg role="img" class="icon"><use href="Bootstrap2024/assets/svg/sprites.svg#it-close-big"></use></svg></span>
                    </button>
                </div>
                <div class="menu-wrapper justify-content-lg-between">
                    <ul class="navbar-nav">
                        <li class="nav-item active">
                            <a class="nav-link  " href="home.jsp"><span>LOGIN</span></a>
                        </li>
                        <li class="nav-item active">
                            <a class="nav-link active  " href="bando_reg.jsp"><span>ACCREDITAMENTO</span></a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>

        <br>
        <!-- BEGIN LOGIN -->
        <div class="container my-5">
            <div class="row justify-content-center">
                <div class="col-12 col-md-8 col-lg-5">

                    <div class="card shadow-sm">

                        <div class="card-header text-center">
                            <h3 class="text-primary fw-bold">
                                UN PASSO IN PI� SICILIA <br>

                            </h3>

                            <% if (Constant.test) { %>
                            <div class="mt-3">
                                <img src="assets/soop/img/beta.png" alt="Beta" height="80" />
                            </div>
                            <% } %>
                        </div>

                        <div class="card-body p-4">

                            <!-- Messaggio errore generico -->
                            <div class="alert alert-danger d-none" role="alert">
                                Inserire Username e Password
                            </div>

                            <!-- Messaggio errore OTP -->
                            <% if (request.getParameter("esito") != null) { %>
                            <div class="alert alert-danger" role="alert">
                                <strong>Errore!</strong> Codice OTP errato o non conforme a quanto richiesto, riprovare.
                            </div>
                            <% }%>

                            <form class="form-resetPass" action="LoginOperations?type=otp" method="post" role="form">
                                <h4 class="text-primary text-center fw-bold">
                                    CONFERMA REGISTRAZIONE <br>

                                </h4>

                                <hr class="border">


                                <div class="mb-4 text-center">
                                    <p class="text-primary fw-semibold">
                                        Inserire la Password Temporanea ricevuta per SMS
                                    </p>
                                </div>

                                <div class="mb-3">
                                    <label for="otp" class="form-label text-primary">
                                        Password Temporanea
                                    </label>

                                    <div class="input-group">
                                        <input 
                                            type="password" 
                                            class="form-control" 
                                            id="otp" 
                                            name="otp"
                                            autocomplete="off"
                                            placeholder="Inserisci password temporanea"
                                            required
                                            >
                                        <button 
                                            class="btn btn-secondary" 
                                            type="button" 
                                            id="togglePassword"
                                            aria-label="Mostra/Nascondi password"
                                            >
                                            <svg class="icon">
                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-password-visible"></use>
                                            </svg>
                                        </button>
                                    </div>                                  
                                </div>

                                <hr class="border">

                                <div class="d-grid gap-2 mt-4">
                                    <button type="submit" class="btn btn-success">
                                        <svg class="icon icon-white me-2">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-check-circle"></use>
                                        </svg>
                                        Conferma
                                    </button>


                                    <a href="home.jsp" class="btn btn-primary">
                                        <svg class="icon icon-white me-2">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-left-circle"></use>
                                        </svg>
                                        Homepage
                                    </a>
                                </div>

                            </form>

                        </div>
                    </div>

                </div>
            </div>
        </div>

        <script>
            document.getElementById("togglePassword").addEventListener("click", function () {
                const passwordInput = document.getElementById("otp");
                const icon = this.querySelector("use");

                if (passwordInput.type === "password") {
                    passwordInput.type = "text";
                    icon.setAttribute("href", "Bootstrap2024/assets/svg/sprites.svg#it-password-invisible");
                } else {
                    passwordInput.type = "password";
                    icon.setAttribute("href", "Bootstrap2024/assets/svg/sprites.svg#it-password-visible");
                }
            });
        </script>



        <div class="logo"> 
            <!--            <img src="assets/soop/img/l4-RT.jpg" alt="" height="54px"/>
                        <img src="assets/soop/img/l1-AR.png" alt="" height="34px"/>
                        <img src="assets/soop/img/logo_blue_1.png" alt="" height="54px"/>-->
        </div>
        <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>
        <!-- END LOGIN -->
        <!--[if lt IE 9]>
<script src="../</script>
<script src="../</script> 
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
        <!-- BEGIN PAGE LEVEL PLUGINS -->
        <script src="</script>
        <script src="</script>
        <script src="</script>
        <!-- END PAGE LEVEL PLUGINS -->
        <!-- BEGIN THEME GLOBAL SCRIPTS -->
        <!-- END THEME GLOBAL SCRIPTS -->
        <!-- BEGIN PAGE LEVEL SCRIPTS -->
        <!-- END PAGE LEVEL SCRIPTS -->
        <!-- BEGIN THEME LAYOUT SCRIPTS -->
        <!-- END THEME LAYOUT SCRIPTS -->

        <!-- custom js -->
        <script src="assets/pages/scripts/custom/home_otp.js" type="text/javascript"></script>
    </body>

</html>