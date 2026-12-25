package com.android.systemui.plugins.keyguard.ui.clocks;

import android.view.View;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.plugins.annotations.GeneratedImport;
import com.android.systemui.plugins.annotations.ProtectedInterface;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import java.util.List;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@GeneratedImport.Container({@GeneratedImport(extraImport = "java.util.ArrayList"), @GeneratedImport(extraImport = AndroidComposeViewAccessibilityDelegateCompat.ClassName)})
@ProtectedInterface(exTypes = {})
/* loaded from: classes3.dex */
public interface ClockFaceLayout extends LockscreenElementProvider {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static /* synthetic */ void getViews$annotations() {
        }
    }

    void applyAodBurnIn(AodClockBurnInModel aodClockBurnInModel);

    @Deprecated
    @ProtectedReturn(statement = "return constraints;")
    ConstraintSet applyConstraints(ConstraintSet constraintSet);

    @Deprecated
    @ProtectedReturn(statement = "return constraints;")
    ConstraintSet applyExternalDisplayPresentationConstraints(ConstraintSet constraintSet);

    @Deprecated
    @ProtectedReturn(statement = "return constraints;")
    ConstraintSet applyPreviewConstraints(ClockPreviewConfig clockPreviewConfig, ConstraintSet constraintSet);

    @ProtectedReturn(statement = "return new ArrayList<View>();")
    List<View> getViews();
}
