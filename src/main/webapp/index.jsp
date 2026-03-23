<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>System Info Dashboard</title>
    <meta charset="UTF-8">

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-8 col-lg-6">
            <div class="card shadow rounded-4 border-0">
                <div class="card-body text-center p-5">

                    <h2 class="text-primary fw-bold mb-3">
                        <i class="bi bi-pc-display me-2"></i>
                        System Info Dashboard
                    </h2>

                    <p class="text-muted mb-4">
                        Nhấn nút để xem thông tin hệ thống từ trình duyệt gửi lên server.
                    </p>

                    <form action="system-info" method="get">
                        <button type="submit" class="btn btn-primary btn-lg rounded-pill">
                            <i class="bi bi-search me-2"></i>
                            Xem thông tin hệ thống
                        </button>
                    </form>

                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>