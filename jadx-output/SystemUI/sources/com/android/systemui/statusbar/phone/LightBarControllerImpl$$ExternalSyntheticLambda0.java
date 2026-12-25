package com.android.systemui.statusbar.phone;

import com.android.internal.view.AppearanceRegion;
import com.android.systemui.statusbar.data.model.StatusBarAppearance;
import java.util.function.Consumer;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LightBarControllerImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ LightBarControllerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i;
        LightBarControllerImpl lightBarControllerImpl = this.f$0;
        StatusBarAppearance statusBarAppearance = (StatusBarAppearance) obj;
        if (statusBarAppearance == null) {
            return;
        }
        switch (statusBarAppearance.getMode().ordinal()) {
            case 0:
                i = 1;
                break;
            case 1:
                i = 3;
                break;
            case 2:
                i = 6;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 7;
                break;
            case 5:
                i = 0;
                break;
            case 6:
                i = 8;
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
        }
        boolean z = lightBarControllerImpl.mStatusBarMode != i;
        lightBarControllerImpl.mStatusBarMode = i;
        boolean z2 = !lightBarControllerImpl.mStatusBarBounds.equals(statusBarAppearance.getBounds());
        lightBarControllerImpl.mStatusBarBounds = statusBarAppearance.getBounds();
        lightBarControllerImpl.onStatusBarAppearanceChanged((AppearanceRegion[]) statusBarAppearance.getAppearanceRegions().toArray(new AppearanceRegion[0]), z, z2, statusBarAppearance.getNavbarColorManagedByIme());
    }
}
