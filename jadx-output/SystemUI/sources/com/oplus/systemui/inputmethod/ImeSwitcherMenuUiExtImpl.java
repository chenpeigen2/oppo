package com.oplus.systemui.inputmethod;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.database.ContentObserver;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.internal.inputmethod.IImeSwitcherMenu;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.inputmethod.ImeSwitcherMenuUiExt;
import com.android.systemui.inputmethod.data.repository.ImeSwitcherMenuRepository;
import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.Assert;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ImeSwitcherMenuUiExtImpl extends ImeSwitcherMenuUiExt {
    private static final String KEY_FOLDING_MODE = "oplus_system_folding_mode";
    private static final String TAG = "ImeSwitcherMenuUiExt";
    private static final String WINDOW_TITLE = "IME Switcher Menu";
    private final BroadcastDispatcher broadcastDispatcher;
    private final ConfigurationController configChangedCallback;
    private final ImeSwitcherMenuUiExtImpl$contentObserver$1 contentObserver;
    private final Context context;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final DisplayManager displayManager;
    private Context latestWindowContext;
    private final ImeSwitcherMenuRepository repository;
    public static final Companion Companion = new Companion();
    public static final Uri URI_FOLDING_MODE = Settings.Global.getUriFor("oplus_system_folding_mode");
    private static final String KEY_IME_SWITCHER_MENU_STYLE = "ime_switcher_menu_style";
    public static final Uri URI_IME_SWITCHER_MENU_STYLE = Settings.Global.getUriFor(KEY_IME_SWITCHER_MENU_STYLE);
    public boolean isCOUIStyle = true;
    private Map<Integer, DisplayUiInstance> userUiInstances = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.inputmethod.ImeSwitcherMenuUiExtImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ ImeSwitcherMenuUiExtImpl this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onUiModeChanged() {
            Slog.d(ImeSwitcherMenuUiExtImpl.TAG, "onUiModeChanged");
            ImeSwitcherMenuUiExtImpl imeSwitcherMenuUiExtImpl = this.this$0;
            imeSwitcherMenuUiExtImpl.latestWindowContext = null;
            ImeSwitcherMenuUiExtImpl.access$dismissAll(imeSwitcherMenuUiExtImpl);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DisplayUiInstance {
        public final int displayId;
        private final Dialog ui;

        public DisplayUiInstance(Dialog dialog, int i) {
            this.ui = dialog;
            this.displayId = i;
        }

        public final Dialog component1() {
            return this.ui;
        }

        public final DisplayUiInstance copy(Dialog dialog, int i) {
            return new DisplayUiInstance(dialog, i);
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

        public final Dialog getUi() {
            return this.ui;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId) + (this.ui.hashCode() * 31);
        }

        public String toString() {
            return "DisplayUiInstance(ui=" + this.ui + ", displayId=" + this.displayId + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.ContentObserver, com.oplus.systemui.inputmethod.ImeSwitcherMenuUiExtImpl$contentObserver$1] */
    public ImeSwitcherMenuUiExtImpl(Context context, DisplayManager displayManager, ImeSwitcherMenuRepository imeSwitcherMenuRepository, BroadcastDispatcher broadcastDispatcher, ConfigurationController configurationController, DialogTransitionAnimator dialogTransitionAnimator) {
        this.context = context;
        this.displayManager = displayManager;
        this.repository = imeSwitcherMenuRepository;
        this.broadcastDispatcher = broadcastDispatcher;
        this.configChangedCallback = configurationController;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        final Handler main = Handler.getMain();
        ?? r3 = new ContentObserver(main) { // from class: com.oplus.systemui.inputmethod.ImeSwitcherMenuUiExtImpl$contentObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                Slog.d("ImeSwitcherMenuUiExt", "onChange: uri = " + uri);
                if (Intrinsics.areEqual(uri, ImeSwitcherMenuUiExtImpl.URI_FOLDING_MODE)) {
                    ImeSwitcherMenuUiExtImpl.access$dismissAll(this.this$0);
                } else if (Intrinsics.areEqual(uri, ImeSwitcherMenuUiExtImpl.URI_IME_SWITCHER_MENU_STYLE)) {
                    this.this$0.updateCOUIStyle();
                }
            }
        };
        this.contentObserver = r3;
        updateCOUIStyle();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        context.getContentResolver().registerContentObserver(URI_FOLDING_MODE, false, r3);
        context.getContentResolver().registerContentObserver(URI_IME_SWITCHER_MENU_STYLE, false, r3);
    }

    public static final void access$dismissAll(ImeSwitcherMenuUiExtImpl imeSwitcherMenuUiExtImpl) {
        Slog.d(TAG, "dismissAll");
        Iterator<T> it = imeSwitcherMenuUiExtImpl.userUiInstances.values().iterator();
        while (it.hasNext()) {
            ((DisplayUiInstance) it.next()).getUi().dismiss();
        }
        imeSwitcherMenuUiExtImpl.userUiInstances.clear();
    }

    @Override // com.android.systemui.inputmethod.ImeSwitcherMenuUiExt
    public final void dismiss(int i) {
        Assert.isMainThread();
        DisplayUiInstance displayUiInstance = this.userUiInstances.get(Integer.valueOf(i));
        if (displayUiInstance != null) {
            Slog.d(TAG, "dismiss: userId = " + i + ", current = " + displayUiInstance);
            displayUiInstance.getUi().dismiss();
            this.userUiInstances.remove(Integer.valueOf(i));
        }
    }

    @Override // com.android.systemui.inputmethod.ImeSwitcherMenuUiExt
    public void show(int i, ImeSwitcherMenuModel imeSwitcherMenuModel) {
        Context context;
        int i2;
        Assert.isMainThread();
        DisplayUiInstance displayUiInstance = this.userUiInstances.get(Integer.valueOf(i));
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("show: userId = ", i, this.userUiInstances.size(), ", size = ", ", current = ");
        sbM.append(displayUiInstance);
        sbM.append(", menuModel = ");
        sbM.append(imeSwitcherMenuModel);
        Slog.d(TAG, sbM.toString());
        if (displayUiInstance != null) {
            if (displayUiInstance.getDisplayId() == imeSwitcherMenuModel.getDisplayId()) {
                return;
            }
            displayUiInstance.getUi().dismiss();
            this.userUiInstances.remove(Integer.valueOf(i));
        }
        int displayId = imeSwitcherMenuModel.getDisplayId();
        Context context2 = this.latestWindowContext;
        if (context2 == null || context2.getDisplayId() != displayId) {
            Display display = this.displayManager.getDisplay(displayId);
            if (display == null) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(displayId, "Invalid display: "));
                return;
            }
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.context.createWindowContext(display, FlexibleUtils.FLEXIBLE_TASK_MENU_DISMISS_EVENT, null), R.style.Theme_COUI_Main);
            COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
            this.latestWindowContext = contextThemeWrapper;
            Slog.d(TAG, "getContext: displayId = " + displayId + ", themeContext = " + contextThemeWrapper + ".");
            context = contextThemeWrapper;
        } else {
            context = context2;
        }
        CharSequence[] charSequenceArr = new CharSequence[imeSwitcherMenuModel.getItems().size()];
        CharSequence[] charSequenceArr2 = new CharSequence[imeSwitcherMenuModel.getItems().size()];
        boolean[] zArr = new boolean[imeSwitcherMenuModel.getItems().size()];
        int i3 = 0;
        int i4 = -1;
        for (Object obj : imeSwitcherMenuModel.getItems()) {
            int i5 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            IImeSwitcherMenu.Item item = (IImeSwitcherMenu.Item) obj;
            charSequenceArr[i3] = item.imeName;
            CharSequence charSequence = item.subtypeName;
            if (charSequence == null) {
                charSequence = "";
            }
            charSequenceArr2[i3] = charSequence;
            if (i4 == -1 && Intrinsics.areEqual(item.imeId, imeSwitcherMenuModel.getSelectedImeId()) && ((item.subtypeIndex == 0 && imeSwitcherMenuModel.getSelectedSubtypeIndex() == -1) || (i2 = item.subtypeIndex) == -1 || i2 == imeSwitcherMenuModel.getSelectedSubtypeIndex())) {
                zArr[i3] = true;
                i4 = i3;
            }
            i3 = i5;
        }
        ImeSwitcherMenuUiExtImpl$createListAdapter$2 imeSwitcherMenuUiExtImpl$createListAdapter$2 = new ImeSwitcherMenuUiExtImpl$createListAdapter$2(context, R.layout.coui_select_dialog_singlechoice, charSequenceArr, charSequenceArr2, zArr, null, false);
        COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(context, R.style.COUIAlertDialog_BottomAssignment).setTitle(context.getText(17042037));
        ImeSwitcherMenuUiExtImpl$showCOUIDialog$builder$1 imeSwitcherMenuUiExtImpl$showCOUIDialog$builder$1 = new ImeSwitcherMenuUiExtImpl$showCOUIDialog$builder$1();
        imeSwitcherMenuUiExtImpl$showCOUIDialog$builder$1.$menuModel = imeSwitcherMenuModel;
        imeSwitcherMenuUiExtImpl$showCOUIDialog$builder$1.this$0 = this;
        imeSwitcherMenuUiExtImpl$showCOUIDialog$builder$1.$userId = i;
        VarHandle.storeStoreFence();
        title.m8896setAdapter((ListAdapter) imeSwitcherMenuUiExtImpl$createListAdapter$2, (DialogInterface.OnClickListener) imeSwitcherMenuUiExtImpl$showCOUIDialog$builder$1);
        title.m8897setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = title.create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.token = alertDialogCreate.getContext().getWindowContextToken();
            attributes.privateFlags |= 16;
            attributes.type = FlexibleUtils.FLEXIBLE_TASK_MENU_DISMISS_EVENT;
            attributes.setTitle(WINDOW_TITLE);
            attributes.setFitInsetsTypes((attributes.getFitInsetsTypes() & (~WindowInsets.Type.statusBars())) | WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
            window.setHideOverlayWindows(true);
            window.addFlags(131072);
            window.addFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        }
        alertDialogCreate.setCanceledOnTouchOutside(true);
        SystemUIDialog.DismissReceiver dismissReceiver = new SystemUIDialog.DismissReceiver(alertDialogCreate, this.broadcastDispatcher, this.dialogTransitionAnimator, true);
        dismissReceiver.register();
        ImeSwitcherMenuUiExtImpl$setupDialogListeners$1 imeSwitcherMenuUiExtImpl$setupDialogListeners$1 = new ImeSwitcherMenuUiExtImpl$setupDialogListeners$1();
        imeSwitcherMenuUiExtImpl$setupDialogListeners$1.$dialog = alertDialogCreate;
        imeSwitcherMenuUiExtImpl$setupDialogListeners$1.this$0 = this;
        imeSwitcherMenuUiExtImpl$setupDialogListeners$1.$menuModel = imeSwitcherMenuModel;
        imeSwitcherMenuUiExtImpl$setupDialogListeners$1.$userId = i;
        VarHandle.storeStoreFence();
        alertDialogCreate.setOnShowListener(imeSwitcherMenuUiExtImpl$setupDialogListeners$1);
        alertDialogCreate.setOnCancelListener(ImeSwitcherMenuUiExtImpl$setupDialogListeners$2.INSTANCE);
        ImeSwitcherMenuUiExtImpl$setupDialogListeners$3 imeSwitcherMenuUiExtImpl$setupDialogListeners$3 = new ImeSwitcherMenuUiExtImpl$setupDialogListeners$3();
        imeSwitcherMenuUiExtImpl$setupDialogListeners$3.$dismissReceiver = dismissReceiver;
        imeSwitcherMenuUiExtImpl$setupDialogListeners$3.this$0 = this;
        imeSwitcherMenuUiExtImpl$setupDialogListeners$3.$userId = i;
        imeSwitcherMenuUiExtImpl$setupDialogListeners$3.$menuModel = imeSwitcherMenuModel;
        VarHandle.storeStoreFence();
        alertDialogCreate.setOnDismissListener(imeSwitcherMenuUiExtImpl$setupDialogListeners$3);
        alertDialogCreate.show();
        Slog.d(TAG, "showCOUIDialog: dialog = " + alertDialogCreate);
        this.userUiInstances.put(Integer.valueOf(i), new DisplayUiInstance(alertDialogCreate, imeSwitcherMenuModel.getDisplayId()));
    }

    public final void updateCOUIStyle() {
        boolean z = Settings.Global.getInt(this.context.getContentResolver(), KEY_IME_SWITCHER_MENU_STYLE, 0) == 0;
        this.isCOUIStyle = z;
        Slog.d(TAG, "updateCOUIStyle: " + z);
    }
}
