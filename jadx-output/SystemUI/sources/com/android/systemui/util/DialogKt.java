package com.android.systemui.util;

import android.R;
import android.app.Dialog;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.window.OnBackInvokedDispatcher;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.animation.back.BackAnimationSpecForSysUiKt;
import com.android.systemui.animation.back.OnBackAnimationCallbackExtensionKt;
import com.android.systemui.animation.back.OnBackAnimationCallbackExtensionKt$$ExternalSyntheticLambda0;
import com.android.systemui.animation.back.OnBackAnimationCallbackExtensionKt$$ExternalSyntheticLambda1;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import java.lang.invoke.VarHandle;
import kotlin.Triple;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class DialogKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.DialogKt$maybeForceFullscreen$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ Dialog $this_maybeForceFullscreen;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$this_maybeForceFullscreen.dismiss();
        }
    }

    public static final Triple<LaunchableFrameLayout, LaunchableFrameLayout, View.OnLayoutChangeListener> maybeForceFullscreen(Dialog dialog, boolean z) {
        dialog.create();
        Window window = dialog.getWindow();
        window.getClass();
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        if (window.getAttributes().width == -1 && window.getAttributes().height == -1) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(dialog.getContext());
        viewGroup.addView(frameLayout, 0, new FrameLayout.LayoutParams(-1, -1));
        LaunchableFrameLayout launchableFrameLayout = new LaunchableFrameLayout(dialog.getContext());
        LaunchableFrameLayout launchableFrameLayout2 = new LaunchableFrameLayout(dialog.getContext());
        launchableFrameLayout.setBackground(viewGroup.getBackground());
        if (z) {
            launchableFrameLayout.setPadding(0, 0, 0, 0);
        }
        window.setBackgroundDrawableResource(R.color.transparent);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_maybeForceFullscreen = dialog;
        VarHandle.storeStoreFence();
        frameLayout.setOnClickListener(anonymousClass1);
        launchableFrameLayout.setClickable(true);
        launchableFrameLayout2.setClickable(true);
        frameLayout.setImportantForAccessibility(2);
        launchableFrameLayout.setImportantForAccessibility(2);
        launchableFrameLayout2.setImportantForAccessibility(2);
        frameLayout.addView(launchableFrameLayout2, new ViewGroup.MarginLayoutParams(window.getAttributes().width, window.getAttributes().width));
        frameLayout.addView(launchableFrameLayout, new FrameLayout.LayoutParams(window.getAttributes().width, window.getAttributes().height, window.getAttributes().gravity));
        int childCount = viewGroup.getChildCount();
        for (int i = 1; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(1);
            viewGroup.removeViewAt(1);
            launchableFrameLayout.addView(childAt);
        }
        window.setLayout(-1, -1);
        DialogKt$maybeForceFullscreen$decorViewLayoutListener$1 dialogKt$maybeForceFullscreen$decorViewLayoutListener$1 = new DialogKt$maybeForceFullscreen$decorViewLayoutListener$1();
        dialogKt$maybeForceFullscreen$decorViewLayoutListener$1.$window = window;
        dialogKt$maybeForceFullscreen$decorViewLayoutListener$1.$dialogContentWithBackground = launchableFrameLayout;
        VarHandle.storeStoreFence();
        viewGroup.addOnLayoutChangeListener(dialogKt$maybeForceFullscreen$decorViewLayoutListener$1);
        return new Triple<>(launchableFrameLayout, launchableFrameLayout2, dialogKt$maybeForceFullscreen$decorViewLayoutListener$1);
    }

    public static final void registerAnimationOnBackInvoked(Dialog dialog, View view, BackAnimationSpec backAnimationSpec) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = dialog.getOnBackInvokedDispatcher();
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        DialogKt$$ExternalSyntheticLambda0 dialogKt$$ExternalSyntheticLambda0 = new DialogKt$$ExternalSyntheticLambda0();
        dialogKt$$ExternalSyntheticLambda0.f$0 = view;
        VarHandle.storeStoreFence();
        DialogKt$$ExternalSyntheticLambda1 dialogKt$$ExternalSyntheticLambda1 = new DialogKt$$ExternalSyntheticLambda1(0);
        dialogKt$$ExternalSyntheticLambda1.f$0 = dialog;
        VarHandle.storeStoreFence();
        OnBackAnimationCallbackExtensionKt.registerOnBackInvokedCallbackOnViewAttached(view, onBackInvokedDispatcher, OnBackAnimationCallbackExtensionKt.onBackAnimationCallbackFrom(backAnimationSpec, displayMetrics, dialogKt$$ExternalSyntheticLambda0, new OnBackAnimationCallbackExtensionKt$$ExternalSyntheticLambda0(), dialogKt$$ExternalSyntheticLambda1, new OnBackAnimationCallbackExtensionKt$$ExternalSyntheticLambda1()), 0);
    }

    public static final void registerAnimationOnBackInvoked(Dialog dialog, View view) {
        BackAnimationSpec.Companion companion = BackAnimationSpec.Companion;
        DialogKt$$ExternalSyntheticLambda1 dialogKt$$ExternalSyntheticLambda1 = new DialogKt$$ExternalSyntheticLambda1(1);
        dialogKt$$ExternalSyntheticLambda1.f$0 = view;
        VarHandle.storeStoreFence();
        registerAnimationOnBackInvoked(dialog, view, BackAnimationSpecForSysUiKt.floatingSystemSurfacesForSysUi(companion, dialogKt$$ExternalSyntheticLambda1));
    }
}
