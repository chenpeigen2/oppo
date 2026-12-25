package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmartspaceElementProvider implements LockscreenElementProvider {
    public static final Companion Companion = new Companion();
    private final Context context;
    private final Lazy elements$delegate;
    private final KeyguardSmartspaceViewModel keyguardSmartspaceViewModel;
    private final KeyguardUnlockAnimationController keyguardUnlockAnimationController;
    private final LockscreenSmartspaceController smartspaceController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00e8  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0105  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0111  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0117  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0172  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x017c  */
        /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LookaheadAndroidView(kotlin.jvm.functions.Function1 r17, androidx.compose.ui.Modifier r18, kotlin.jvm.functions.Function1 r19, kotlin.jvm.functions.Function1 r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
            /*
                Method dump skipped, instructions count: 406
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.Companion.LookaheadAndroidView(kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
        }
    }

    public SmartspaceElementProvider(Context context, LockscreenSmartspaceController lockscreenSmartspaceController, KeyguardUnlockAnimationController keyguardUnlockAnimationController, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel) {
        this.context = context;
        this.smartspaceController = lockscreenSmartspaceController;
        this.keyguardUnlockAnimationController = keyguardUnlockAnimationController;
        this.keyguardSmartspaceViewModel = keyguardSmartspaceViewModel;
        SmartspaceElementProvider$$ExternalSyntheticLambda0 smartspaceElementProvider$$ExternalSyntheticLambda0 = new SmartspaceElementProvider$$ExternalSyntheticLambda0();
        smartspaceElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(smartspaceElementProvider$$ExternalSyntheticLambda0);
    }

    public static final View access$setupDate(SmartspaceElementProvider smartspaceElementProvider, Context context, boolean z, Function1 function1) {
        LinearLayout linearLayout = (LinearLayout) smartspaceElementProvider.smartspaceController.buildAndConnectDateView(context, z);
        function1.invoke(linearLayout);
        return linearLayout;
    }

    public static final void access$updateDWA(SmartspaceElementProvider smartspaceElementProvider, LinearLayout linearLayout, boolean z, boolean z2) {
        View viewBuildAndConnectWeatherView;
        smartspaceElementProvider.getClass();
        View viewFindViewById = linearLayout.findViewById(z2 ? R.id.weather_smartspace_view_large : R.id.weather_smartspace_view);
        if (viewFindViewById != null) {
            if (z) {
                return;
            }
            linearLayout.removeView(viewFindViewById);
        } else {
            if (!z || (viewBuildAndConnectWeatherView = smartspaceElementProvider.smartspaceController.buildAndConnectWeatherView(linearLayout.getContext(), z2)) == null) {
                return;
            }
            linearLayout.addView(viewBuildAndConnectWeatherView, (linearLayout.getChildCount() == 0 ? 1 : 0) ^ 1);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<MovableLockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CardsElement implements MovableLockscreenElement {
        private final Context context;
        private final MovableElementKey key = LockscreenElementKeys.Smartspace.INSTANCE.getCards();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;
        private final Lazy view$delegate;

        public static View $r8$lambda$ZkNrUqNYRYtRMq3cRspnf_Kgp5o(SmartspaceElementProvider smartspaceElementProvider, CardsElement cardsElement) {
            smartspaceElementProvider.keyguardUnlockAnimationController.setLockscreenSmartspace(cardsElement.getView());
            return cardsElement.getView();
        }

        public CardsElement() {
            this.context = SmartspaceElementProvider.this.context;
            SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0 smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0 = new SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0(0);
            smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0.f$0 = SmartspaceElementProvider.this;
            smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            this.view$delegate = LazyKt__LazyJVMKt.lazy(smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0);
        }

        private final View getView() {
            return (View) this.view$delegate.getValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x0103  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.MovableElementContentScope> r13, androidx.compose.runtime.Composer r14, int r15) {
            /*
                Method dump skipped, instructions count: 441
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.CardsElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public BaseLockscreenElement.ElementSource getSource() {
            return this.source;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public MovableElementKey getKey() {
            return this.key;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DWAColumnElement implements MovableLockscreenElement {
        private final Context context;
        public final boolean isLargeClock;
        private final MovableElementKey key;
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;
        private final Lazy view$delegate;

        public DWAColumnElement(MovableElementKey movableElementKey, boolean z) {
            this.key = movableElementKey;
            this.isLargeClock = z;
            this.context = SmartspaceElementProvider.this.context;
            SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0 smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0 = new SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0(1);
            smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0.f$0 = SmartspaceElementProvider.this;
            smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            this.view$delegate = LazyKt__LazyJVMKt.lazy(smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final View getView() {
            return (View) this.view$delegate.getValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x00ac  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.MovableElementContentScope> r18, androidx.compose.runtime.Composer r19, int r20) {
            /*
                Method dump skipped, instructions count: 288
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.DWAColumnElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public BaseLockscreenElement.ElementSource getSource() {
            return this.source;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public MovableElementKey getKey() {
            return this.key;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DWARowElement implements MovableLockscreenElement {
        private final Context context;
        public final boolean isLargeClock;
        private final MovableElementKey key;
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;
        private final Lazy view$delegate;

        public DWARowElement(MovableElementKey movableElementKey, boolean z) {
            this.key = movableElementKey;
            this.isLargeClock = z;
            this.context = SmartspaceElementProvider.this.context;
            SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0 smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0 = new SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0(2);
            smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0.f$0 = SmartspaceElementProvider.this;
            smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            this.view$delegate = LazyKt__LazyJVMKt.lazy(smartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final View getView() {
            return (View) this.view$delegate.getValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.MovableElementContentScope> r13, androidx.compose.runtime.Composer r14, int r15) {
            /*
                Method dump skipped, instructions count: 269
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.DWARowElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public BaseLockscreenElement.ElementSource getSource() {
            return this.source;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public MovableElementKey getKey() {
            return this.key;
        }
    }
}
