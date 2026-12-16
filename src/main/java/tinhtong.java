public class tinhtong {
    public int tinhtong (int[] arr){
        int tong = 0;
        for (int x : arr){
            if (x < 1 || x > 1000)
                throw new IllegalArgumentException("Phan tu 0 hop le");
            tong += x;
        }
        return tong;
    }
}
