
public class StaticInstance {

	static int i;;
	int y;

	
	static
	{
		StaticInstance s1 = new StaticInstance();
		s1.y=100;
		System.out.print(s1.y);
	}
	{
		i=50;
		y=89;
		System.out.print(i);
		System.out.print(y);
	}
	public void a() {
		i = 20;
		y=40;
		System.out.print(i);
		System.out.print(y);

	}

	public static void b() {
		//y = 10;
//		System.out.print(y);
//		static int z;
		int d=10;
		System.out.print(d);
	}

	public static void main(String[] args) {

		StaticInstance s = new StaticInstance();
		s.a();
		StaticInstance.b();
	}

}
