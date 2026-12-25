package com.oplus.systemui.navigationbar.eximpl;

import android.content.Context;
import android.graphics.Rect;
import com.android.systemui.navigationbar.NavigationBarSubDisplayEx;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.oplus.systemui.navigationbar.gesture.subdisplay.ConfigurationOnSubDisplay;
import com.oplus.systemui.navigationbar.gesture.subdisplay.SecondaryRotationWatcher;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NavigationBarSubDisplayExImpl extends NavigationBarSubDisplayEx {
    @Override // com.android.systemui.navigationbar.NavigationBarSubDisplayEx
    public void createSecondaryRotationWatcher(Context context, EdgeBackGestureHandler edgeBackGestureHandler) {
        new SecondaryRotationWatcher(context, edgeBackGestureHandler);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarSubDisplayEx
    public int getSecondaryRotation() {
        return SecondaryRotationWatcher.Companion.getSecondaryRotation();
    }

    @Override // com.android.systemui.navigationbar.NavigationBarSubDisplayEx
    public Rect getSubScreenBounds(Context context, int i) {
        return ConfigurationOnSubDisplay.Companion.getInstance(context).getScreenBounds(i);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarSubDisplayEx
    public boolean isSecondaryDisplay(Context context, int i) {
        OplusSubDisplayUtils companion = OplusSubDisplayUtils.Companion.getInstance(context);
        return companion.getSupportSubDisplay() && i == companion.getSecondaryDisplayId();
    }

    @Override // com.android.systemui.navigationbar.NavigationBarSubDisplayEx
    public boolean isSubDisplayId(Context context, int i) {
        ConfigurationOnSubDisplay.Companion.getInstance(context).getClass();
        return ConfigurationOnSubDisplay.isSubDisplayId(i);
    }
}
