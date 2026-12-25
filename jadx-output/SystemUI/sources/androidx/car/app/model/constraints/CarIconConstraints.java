package androidx.car.app.model.constraints;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CarIconConstraints {
    public static final CarIconConstraints DEFAULT;
    public int[] mAllowedTypes;

    static {
        CarIconConstraints carIconConstraints = new CarIconConstraints();
        carIconConstraints.mAllowedTypes = new int[]{1, 2};
        VarHandle.storeStoreFence();
        DEFAULT = carIconConstraints;
    }

    public final void validateOrThrow(CarIcon carIcon) {
        if (carIcon == null || carIcon.getType() != 1) {
            return;
        }
        IconCompat icon = carIcon.getIcon();
        if (icon == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Custom icon does not have a backing IconCompat");
            return;
        }
        int type = icon.getType();
        for (int i : this.mAllowedTypes) {
            if (type == i) {
                if (type != 4 || "content".equalsIgnoreCase(icon.getUri().getScheme())) {
                    return;
                }
                Gson$$ExternalSyntheticBUOutline0.m(icon, "Unsupported URI scheme for: ");
                return;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(type, "Custom icon type is not allowed: "));
    }
}
