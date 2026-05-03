import java.util.Scanner;

public class XuLy {

	public static void main(String[] args) {
		//B1: Khai báo hằng số xác định số lượng số cần nhập
		//B2: Khai báo biến sum
		//B3: Thông báo tiêu đề chương trình
		//B4: Thông báo nhập số thứ nhất
		//B5: Cộng số thứ nhất vào sum
		//B6: Áp dụng Bước 4, 5 cho tới lần nhập thứ năm
		//B7: Tính trung bình
		//    Công thức: sum / hằng số xác định số lượng
		//B8: In kết quả
		
		final int COUNT_NUMBER = 5;
		int sum = 0;
		Scanner scan = new Scanner(System.in);
		System.out.println("Tính trung bình năm số nhập");
		System.out.print("Vui lòng nhập số thứ nhất: ");
		sum += Integer.parseInt(scan.nextLine());
		System.out.print("Vui lòng nhập số thứ hai: ");
		sum += Integer.parseInt(scan.nextLine());
		System.out.print("Vui lòng nhập số thứ ba: ");
		sum += Integer.parseInt(scan.nextLine());
		System.out.print("Vui lòng nhập số thứ bốn: ");
		sum += Integer.parseInt(scan.nextLine());
		System.out.print("Vui lòng nhập số thứ năm: ");
		sum += Integer.parseInt(scan.nextLine());
		
		float averge = (1.0f * sum) / COUNT_NUMBER;
		System.out.print("Trung bình của năm số nhập là: " + averge);
	}

}
