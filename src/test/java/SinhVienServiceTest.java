import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SinhVienServiceTest {
    private SinhVienService service;

    @BeforeEach
    private void Setup(){
        service = new SinhVienService();
        service.them(new SinhVien("TH001", "Quang", 17, 0f, 4, "CNTT"));
    }

    private SinhVien sv(float diemTB){
        return new SinhVien("TH001", "Quang", 18, diemTB, 5, "CNTT");
    }

    @Test
    public void HL_1d(){
        boolean thucte = service.sua(sv(1f));
        assertTrue(thucte);
        assertEquals(1f, service.timtheoMa("TH001").getDiemTB());
    }
    @Test
    public void HL_10d(){
        boolean thucte = service.sua(sv(10f));
        assertTrue(thucte);
        assertEquals(10f, service.timtheoMa("TH001").getDiemTB());
    }

    @Test
    public void KHL_maSV_botrong(){
        SinhVien sv = new SinhVien(null,"Quang", 19, 9f, 5,"CNNT");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void KHL_ten_botrong(){
        SinhVien sv = new SinhVien("TH001",null, 19, 9f, 5,"CNNT");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void KHL_chuyenNganh_botrong(){
        SinhVien sv = new SinhVien("TH001","", 19, 9f, 5,null);
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }
}
