<div class="it-header-navbar-wrapper" style="background-color: #004D99;">
    <div class="container-xxl">
        <div class="d-flex justify-content-end align-items-center py-2">

            <a class="d-flex align-items-center me-4 text-white text-decoration-none">
                <svg class="icon icon-white icon-sm me-1">
                <use href="Bootstrap2024/assets/svg/sprites.svg#it-user"></use>
                </svg>
                <span><%= session.getAttribute("username")%></span>
            </a>

            <a class="d-flex align-items-center text-white text-decoration-none" href="LoginOperations?type=out" title="Esci">
                <svg class="icon icon-white icon-sm me-1">
                <use href="Bootstrap2024/assets/svg/sprites.svg#it-logout"></use>
                </svg>
                Esci
            </a>

        </div>
    </div>
</div>
