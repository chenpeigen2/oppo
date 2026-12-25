package com.android.systemui.inputmethod.ui.binder;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.IndentingPrintWriter;
import android.view.Display;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.inputmethod.ui.ImeSwitcherMenuUi;
import com.android.systemui.inputmethod.ui.view.ImeSwitcherMenuDialogDelegate;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuBinderViewModel;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import com.android.systemui.util.Assert;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ImeSwitcherMenuBinder implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ImeSwitcherMenuBinder";
    private final Context context;
    private final DisplayManager displayManager;
    private Context latestWindowContext;
    private final ImeSwitcherMenuBinder$listener$1 listener;
    private final ImeSwitcherMenuUi.Factory uiFactory;
    private Map<Integer, DisplayUiInstance> userUiInstances;
    private final ImeSwitcherMenuBinderViewModel viewModel;
    private final ImeSwitcherMenuViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DisplayUiInstance {
        public final int displayId;
        private final ImeSwitcherMenuUi ui;

        public DisplayUiInstance(ImeSwitcherMenuUi imeSwitcherMenuUi, int i) {
            this.ui = imeSwitcherMenuUi;
            this.displayId = i;
        }

        public final ImeSwitcherMenuUi component1() {
            return this.ui;
        }

        public final DisplayUiInstance copy(ImeSwitcherMenuUi imeSwitcherMenuUi, int i) {
            return new DisplayUiInstance(imeSwitcherMenuUi, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplayUiInstance)) {
                return false;
            }
            DisplayUiInstance displayUiInstance = (DisplayUiInstance) obj;
            return Intrinsics.areEqual(this.ui, displayUiInstance.ui) && this.displayId == displayUiInstance.displayId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final ImeSwitcherMenuUi getUi() {
            return this.ui;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId) + (this.ui.hashCode() * 31);
        }

        public String toString() {
            return "DisplayUiInstance(ui=" + this.ui + ", displayId=" + this.displayId + ")";
        }
    }

    public ImeSwitcherMenuBinder(ImeSwitcherMenuBinderViewModel imeSwitcherMenuBinderViewModel, ImeSwitcherMenuUi.Factory factory, ImeSwitcherMenuViewModel.Factory factory2, Context context, DisplayManager displayManager) {
        this.viewModel = imeSwitcherMenuBinderViewModel;
        this.uiFactory = factory;
        this.viewModelFactory = factory2;
        this.context = context;
        this.displayManager = displayManager;
        ImeSwitcherMenuBinder$listener$1 imeSwitcherMenuBinder$listener$1 = new ImeSwitcherMenuBinder$listener$1();
        imeSwitcherMenuBinder$listener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.listener = imeSwitcherMenuBinder$listener$1;
        this.userUiInstances = new LinkedHashMap();
    }

    public static final void access$updateUiState(ImeSwitcherMenuBinder imeSwitcherMenuBinder, int i, Integer num, Integer num2) {
        ImeSwitcherMenuUi ui;
        if (num == null || num2 == null) {
            DisplayUiInstance displayUiInstanceRemove = imeSwitcherMenuBinder.userUiInstances.remove(Integer.valueOf(i));
            if (displayUiInstanceRemove == null || (ui = displayUiInstanceRemove.getUi()) == null) {
                return;
            }
            ((ImeSwitcherMenuDialogDelegate) ui).dismiss();
            return;
        }
        DisplayUiInstance displayUiInstance = imeSwitcherMenuBinder.userUiInstances.get(Integer.valueOf(i));
        if (displayUiInstance != null && displayUiInstance.getDisplayId() != num2.intValue()) {
            ((ImeSwitcherMenuDialogDelegate) displayUiInstance.getUi()).dismiss();
            imeSwitcherMenuBinder.userUiInstances.remove(Integer.valueOf(i));
        }
        Map<Integer, DisplayUiInstance> map = imeSwitcherMenuBinder.userUiInstances;
        Integer numValueOf = Integer.valueOf(i);
        DisplayUiInstance displayUiInstance2 = map.get(numValueOf);
        if (displayUiInstance2 == null) {
            ImeSwitcherMenuUi.Factory factory = imeSwitcherMenuBinder.uiFactory;
            int iIntValue = num2.intValue();
            Context contextCreateWindowContext = imeSwitcherMenuBinder.latestWindowContext;
            if (contextCreateWindowContext == null || contextCreateWindowContext.getDisplayId() != iIntValue) {
                Display display = imeSwitcherMenuBinder.displayManager.getDisplay(iIntValue);
                if (display == null) {
                    Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(iIntValue, "Invalid display: "));
                    return;
                } else {
                    contextCreateWindowContext = imeSwitcherMenuBinder.context.createWindowContext(display, FlexibleUtils.FLEXIBLE_TASK_MENU_DISMISS_EVENT, null);
                    imeSwitcherMenuBinder.latestWindowContext = contextCreateWindowContext;
                }
            }
            int iIntValue2 = num.intValue();
            ImeSwitcherMenuBinder$$ExternalSyntheticLambda0 imeSwitcherMenuBinder$$ExternalSyntheticLambda0 = new ImeSwitcherMenuBinder$$ExternalSyntheticLambda0();
            imeSwitcherMenuBinder$$ExternalSyntheticLambda0.f$0 = imeSwitcherMenuBinder;
            imeSwitcherMenuBinder$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            displayUiInstance2 = new DisplayUiInstance(factory.create(contextCreateWindowContext, iIntValue2, imeSwitcherMenuBinder$$ExternalSyntheticLambda0), num2.intValue());
            map.put(numValueOf, displayUiInstance2);
        }
        ImeSwitcherMenuDialogDelegate imeSwitcherMenuDialogDelegate = (ImeSwitcherMenuDialogDelegate) displayUiInstance2.getUi();
        imeSwitcherMenuDialogDelegate.getClass();
        Assert.isMainThread();
        if (imeSwitcherMenuDialogDelegate.isShowing()) {
            return;
        }
        imeSwitcherMenuDialogDelegate.createDialog().show();
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.append(TAG).println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Map<Integer, DisplayUiInstance> map = this.userUiInstances;
            ImeSwitcherMenuBinder$dump$1$1 imeSwitcherMenuBinder$dump$1$1 = new ImeSwitcherMenuBinder$dump$1$1();
            imeSwitcherMenuBinder$dump$1$1.$writer = indentingPrintWriterAsIndenting;
            VarHandle.storeStoreFence();
            map.forEach(imeSwitcherMenuBinder$dump$1$1);
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.viewModel.registerDisplayChangeListener(this.listener);
    }
}
