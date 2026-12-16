import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private void validate(SinhVien sv){
        if (sv == null)
            throw new IllegalArgumentException("sv ko dc bo trong");
        if (sv.getMaSV() == null || sv.getMaSV().trim().isEmpty())
            throw new IllegalArgumentException("maSV ko dc bo trong");
        if (sv.getTen() == null || sv.getTen().trim().isEmpty())
            throw new IllegalArgumentException("ten ko dc bo trong");
        if (sv.getChuyenNganh() == null || sv.getChuyenNganh().trim().isEmpty())
            throw new IllegalArgumentException("chuyenNganh ko dc bo trong");
        if (sv.getTuoi() < 0)
            throw new IllegalArgumentException("tuoi phai lon hon 0");
        if (sv.getKyHoc() < 0)
            throw new IllegalArgumentException("kyHoc phai lon hon 0");
        if (sv.getDiemTB() < 0 || sv.getDiemTB() > 10)
            throw new IllegalArgumentException("diemTB phai tu 0-10");
    }
    private final List<SinhVien> danhSach = new ArrayList<>();

    private List<SinhVien> getDanhSach(){
        return danhSach;
    }

    public void them(SinhVien sv){
        danhSach.add(sv);
    }

    public SinhVien timtheoMa(String maSV){
        for (SinhVien sv : danhSach){
            if (sv.getMaSV().equals(maSV))
                return sv;
        }
        return null;
    }

    public boolean sua(SinhVien svMoi){
        validate(svMoi);
        SinhVien svCu = timtheoMa(svMoi.getMaSV());
        if (svCu == null)
            return false;
        svCu.setMaSV(svMoi.getMaSV());
        svCu.setTen(svMoi.getTen());
        svCu.setTuoi(svMoi.getTuoi());
        svCu.setDiemTB(svMoi.getDiemTB());
        svCu.setKyHoc(svMoi.getKyHoc());
        svCu.setChuyenNganh(svMoi.getChuyenNganh());
        return true;
    }
}
