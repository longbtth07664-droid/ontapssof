import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private SinhVienService service = new SinhVienService();
    @BeforeEach
    public void  setup(){
        service= new SinhVienService();
        service.themsv(new SinhVien("sv01","bui thanh long",18,10,2,"IT"));

    }
    @Test
    public void HL_diem0(){
        SinhVien sv = new SinhVien("sv01","bui thanh long",18,0,2,"IT");
        assertTrue(service.suasv(sv));
    }
    @Test
    public void KHL_bien11(){
        SinhVien sv = new SinhVien("sv01","bui thanh long",18,11,2,"IT");
        assertThrows(IllegalArgumentException.class,() -> service.suasv(sv));
    }
    @Test
    public void KHL_bienam0(){
        SinhVien sv = new SinhVien("sv01","bui thanh long",18,0,2,"IT");
    }


}