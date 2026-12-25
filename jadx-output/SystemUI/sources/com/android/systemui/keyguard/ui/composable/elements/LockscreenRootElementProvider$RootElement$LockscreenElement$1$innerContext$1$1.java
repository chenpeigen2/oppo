package com.android.systemui.keyguard.ui.composable.elements;

import com.android.compose.animation.scene.Key;
import com.android.systemui.keyguard.ui.composable.BurnInTracker;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenRootViewModel;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenRootElementProvider$RootElement$LockscreenElement$1$innerContext$1$1 implements Function2 {
    public /* synthetic */ BurnInTracker $burnInTracker;
    public /* synthetic */ Function1 $onSettingsMenuPlaced;
    public /* synthetic */ LockscreenRootViewModel $viewModel;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Key key = (Key) obj;
        long jM6367unboximpl = ((VRectF) obj2).m6367unboximpl();
        BurnInTracker burnInTracker = this.$burnInTracker;
        LockscreenRootViewModel lockscreenRootViewModel = this.$viewModel;
        if (Intrinsics.areEqual(key, LockscreenElementKeys.Clock.INSTANCE.getSmall())) {
            burnInTracker.getOnSmallClockTopChanged().invoke(Float.valueOf(VRectF.m6360getTopimpl(jM6367unboximpl)));
            lockscreenRootViewModel.setSmallClockBottom(VRectF.m6354getBottomimpl(jM6367unboximpl));
        } else if (Intrinsics.areEqual(key, LockscreenElementKeys.Smartspace.INSTANCE.getCards())) {
            burnInTracker.getOnSmartspaceTopChanged().invoke(Float.valueOf(VRectF.m6360getTopimpl(jM6367unboximpl)));
            lockscreenRootViewModel.setSmartspaceCardBottom(VRectF.m6354getBottomimpl(jM6367unboximpl));
        } else {
            LockscreenElementKeys lockscreenElementKeys = LockscreenElementKeys.INSTANCE;
            if (Intrinsics.areEqual(key, lockscreenElementKeys.getMediaCarousel())) {
                lockscreenRootViewModel.setMediaPlayerBottom(VRectF.m6354getBottomimpl(jM6367unboximpl));
            } else {
                LockscreenElementKeys.Shortcuts shortcuts = LockscreenElementKeys.Shortcuts.INSTANCE;
                if (Intrinsics.areEqual(key, shortcuts.getStart()) || Intrinsics.areEqual(key, shortcuts.getEnd())) {
                    lockscreenRootViewModel.setShortcutTop(VRectF.m6360getTopimpl(jM6367unboximpl));
                } else if (Intrinsics.areEqual(key, lockscreenElementKeys.getSettingsMenu())) {
                    this.$onSettingsMenuPlaced.invoke(VRectF.m6343boximpl(jM6367unboximpl));
                }
            }
        }
        return Unit.INSTANCE;
    }
}
