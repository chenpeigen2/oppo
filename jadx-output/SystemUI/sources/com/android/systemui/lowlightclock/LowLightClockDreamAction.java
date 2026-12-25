package com.android.systemui.lowlightclock;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import com.android.dream.lowlight.LowLightDreamManager;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import dagger.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LowLightClockDreamAction extends ExclusiveActivatable {
    public static final Companion Companion = new Companion();
    public static boolean componentEnabled;
    private final Lazy lowLightDreamManager;
    private final ComponentName lowLightDreamService;
    private final PackageManager packageManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LowLightClockDreamAction(PackageManager packageManager, Lazy lazy, ComponentName componentName) {
        this.packageManager = packageManager;
        this.lowLightDreamManager = lazy;
        this.lowLightDreamService = componentName;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        setEnabled(true);
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onDeactivated(Continuation continuation) {
        setEnabled(false);
        return Unit.INSTANCE;
    }

    public final void setEnabled(boolean z) {
        ComponentName componentName = this.lowLightDreamService;
        if (componentName == null) {
            return;
        }
        if (!componentEnabled) {
            this.packageManager.setComponentEnabledSetting(componentName, 1, 1);
            componentEnabled = true;
        }
        ((LowLightDreamManager) this.lowLightDreamManager.get()).setAmbientLightMode(z ? 2 : 1);
    }
}
