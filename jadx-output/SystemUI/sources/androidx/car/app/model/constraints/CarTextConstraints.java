package androidx.car.app.model.constraints;

import androidx.car.app.model.CarIconSpan;
import androidx.car.app.model.CarText;
import androidx.car.app.model.ClickableSpan;
import androidx.car.app.model.DistanceSpan;
import androidx.car.app.model.DurationSpan;
import androidx.car.app.model.ForegroundCarColorSpan;
import androidx.car.app.model.TimerSpan;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CarTextConstraints {
    public static final CarTextConstraints COLOR_ONLY;
    public static final CarTextConstraints TEXT_AND_ICON;
    public static final CarTextConstraints TEXT_ONLY;
    public final HashSet mAllowedTypes;
    public static final CarTextConstraints CONSERVATIVE = new CarTextConstraints(Collections.EMPTY_LIST);
    public static final CarTextConstraints UNCONSTRAINED = new CarTextConstraints(Arrays.asList(CarIconSpan.class, ClickableSpan.class, DistanceSpan.class, DurationSpan.class, TimerSpan.class, ForegroundCarColorSpan.class));

    static {
        new CarTextConstraints(Arrays.asList(ClickableSpan.class, DistanceSpan.class, DurationSpan.class, TimerSpan.class));
        COLOR_ONLY = new CarTextConstraints(Arrays.asList(ForegroundCarColorSpan.class));
        TEXT_ONLY = new CarTextConstraints(Arrays.asList(DistanceSpan.class, DurationSpan.class, TimerSpan.class));
        TEXT_AND_ICON = new CarTextConstraints(Arrays.asList(DistanceSpan.class, DurationSpan.class, TimerSpan.class, CarIconSpan.class));
        new CarTextConstraints(Arrays.asList(DistanceSpan.class, DurationSpan.class, TimerSpan.class, ForegroundCarColorSpan.class));
        new CarTextConstraints(Arrays.asList(DistanceSpan.class, DurationSpan.class, TimerSpan.class, ForegroundCarColorSpan.class, CarIconSpan.class));
    }

    public CarTextConstraints(List list) {
        this.mAllowedTypes = new HashSet(list);
    }

    public final void checkSupportedSpans(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Class<?> cls = ((CarText.SpanWrapper) it.next()).getCarSpan().getClass();
            if (!this.mAllowedTypes.contains(cls)) {
                Path$$ExternalSyntheticBUOutline0.m("CarSpan type is not allowed: ".concat(cls.getSimpleName()));
                return;
            }
        }
    }

    public final void validateOrThrow(CarText carText) {
        checkSupportedSpans(carText.getSpans());
        Iterator<List<CarText.SpanWrapper>> it = carText.getSpansForVariants().iterator();
        while (it.hasNext()) {
            checkSupportedSpans(it.next());
        }
    }
}
