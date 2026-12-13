import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTratuoiTest {
    KiemTratuoi ktra = new KiemTratuoi();
    @BeforeEach
    public void setup(){
        ktra= new KiemTratuoi();
    }
    @Test
    public void HL_bien18(){
        assertTrue(ktra.Kiemtradotuoi(18));
    }
    @Test
    public void HL_bien60(){
        assertTrue(ktra.Kiemtradotuoi(60));
    }
    @Test
    public void KHL_bien17(){
        assertThrows(IllegalArgumentException.class,() -> ktra.Kiemtradotuoi(17));
    }
    @Test
    public void KHL_tuoi61(){
        assertThrows(IllegalArgumentException.class,() -> ktra.Kiemtradotuoi(61));
    }
    @Test
    public void HL_bien19(){
        assertTrue(ktra.Kiemtradotuoi(19));
    }


}