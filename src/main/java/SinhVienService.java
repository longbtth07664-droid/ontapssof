import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    List<SinhVien> dssv = new ArrayList<>();
    public void Validate(SinhVien sv){
        if(sv==null){
            throw new IllegalArgumentException("Sinh vien trong");
        }if(sv.getMa()==null||sv.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("ma trong");
        }if(sv.getTen()==null||sv.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("ten trong");
        }if(sv.getChuyennganh()==null||sv.getChuyennganh().trim().isEmpty()){
            throw new IllegalArgumentException("chuyen nganh trong");
        }if(sv.getDiemtrungbinh()<0||sv.getDiemtrungbinh()>10){
            throw new IllegalArgumentException("diem khong hop le");
        }

    }
    public boolean themsv(SinhVien sv){
        dssv.add(sv);
        return  true;
    }
    public boolean suasv(SinhVien sv){
        Validate(sv);
        for( SinhVien ex : dssv){
            if(ex.getMa().equals(sv.getMa())){
                ex.setTen(sv.getTen());
                ex.setChuyennganh(sv.getChuyennganh());
                ex.setDiemtrungbinh(sv.getDiemtrungbinh());
                ex.setHocky(sv.getHocky());
                ex.setTuoi(sv.getTuoi());
                return true;
            }
        }
        throw new IllegalArgumentException("khong tim thay ma");
    }
}
