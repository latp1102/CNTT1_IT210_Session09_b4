package org.example.session09_b4.controller;

public class P1 {
    // GIẢI PHÁP 1:
    // <input type="hidden" th:field="*{fullName}">
    // GIẢI PHÁP 2:
    // <form th:object="${seller}">
    //    <input type="hidden" th:field="*{fullName}">
    //    <input type="hidden" th:field="*{email}">
    //    Shop Name:
    //    <input th:field="*{shopName}">
    //</form>


    // P2
    // Tiêu chí|	        |Hidden Input|	 |@SessionAttributes
    // Bảo mật	|           |User F12 sửa đc|Không sửa được
    // Data nằm ở đâu|	    | Client	     |Server
    // Code phức tạo|       | Dễ	         |Trung bình
    // Nguy cơ sửa dữ liệu	| Cao	         |Thấp
    // Rủi ro RAM Server    | Không	         |Có
}
