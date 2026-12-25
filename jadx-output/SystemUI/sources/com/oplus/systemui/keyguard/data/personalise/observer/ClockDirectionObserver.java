package com.oplus.systemui.keyguard.data.personalise.observer;

import android.content.Context;
import android.net.Uri;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.BrandUtils;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockDirectionObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    public static final int DEFAULT_VALUE;
    public static final String ENABLE_LAND_CLOCK_SWITCH = "enable_land_clock_screen_clock_switch";
    private static final String TAG = "ClockDirectionObserver";
    private final Context context;
    private Integer data = Integer.valueOf(DEFAULT_VALUE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getClockDirection(Context context) {
            return MultiUserContentHelper.Companion.getSecureIntValue(context, "enable_land_clock_screen_clock_switch", ClockDirectionObserver.DEFAULT_VALUE, KeyguardUpdateMonitor.getCurrentUser());
        }

        public final void resetClockDirection(Context context) {
            MultiUserContentHelper.Companion.setSecureIntValue(context, "enable_land_clock_screen_clock_switch", ClockDirectionObserver.DEFAULT_VALUE, KeyguardUpdateMonitor.getCurrentUser());
        }
    }

    static {
        BrandUtils.INSTANCE.getClass();
        BrandUtils brandUtils = BrandUtils.INSTANCE;
        DEFAULT_VALUE = 1;
    }

    public ClockDirectionObserver(Context context) {
        this.context = context;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Context getContext() {
        return this.context;
    }

    public final Integer getData() {
        return this.data;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "enable_land_clock_screen_clock_switch";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSecureUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Integer numValueOf;
        KgdLogUtil.w(TAG, "onChange: selfChange=" + z + " userid=" + KeyguardUpdateMonitor.getCurrentUser());
        Context context = getContext();
        if (context != null) {
            numValueOf = Integer.valueOf(Companion.getClockDirection(context));
        } else {
            KgdLogUtil.w(TAG, "onChange: Context is null!");
            numValueOf = Integer.valueOf(DEFAULT_VALUE);
        }
        this.data = numValueOf;
        super.onChange(z);
    }
}
