package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.android.systemui.R;
import com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyInstance;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelContentLayout;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyboardshortcuts.OplusTabletShortcutAdapter;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusDeviceLayoutConfig;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusKeyboardShortcutsHelper;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusKeyboardShortcutsSettings;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.interactor.OplusKeyboardShortcutsListMapper;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.interactor.OplusShortcutListItem;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui.OplusShortcutDialogStarter;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.utils.OplusShortcutKeventSymbolBuilder;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusShortcutUIManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusShortcutUIManager";
    private AlertDialog alertDialog;
    private final Context context;
    private COUIBottomSheetDialog couiBottomSheetDialog;
    private OplusOnDialogDismissListener dismissListener;
    public boolean dismissingForConfigChange;
    private final OplusKeyboardShortcutsHelper keyboardShortcutsHelper;
    private final OplusKeyboardShortcutsListMapper keyboardShortcutsListMapper;
    public int lastOrientation;
    public boolean nightMode;
    private final OplusShortcutKeventSymbolBuilder shortcutKeventSymbolBuilder;
    private List<? extends OplusShortcutListItem> lastShortcutList = CollectionsKt__CollectionsKt.emptyList();
    public int lastKeyboardDeviceId = -1;
    private Configuration mLastConfiguration = new Configuration();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui.OplusShortcutUIManager$showKeyboardShortcuts$10, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass10 implements DialogInterface.OnShowListener {
        public /* synthetic */ OplusShortcutUIManager this$0;

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            FrameLayout frameLayout;
            AlertDialog alertDialog = this.this$0.alertDialog;
            View viewFindViewById = alertDialog != null ? alertDialog.findViewById(R.id.contentPanel) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.weight = 1.0f;
                }
                LinearLayoutCompat.LayoutParams layoutParams3 = layoutParams instanceof LinearLayoutCompat.LayoutParams ? (LinearLayoutCompat.LayoutParams) layoutParams : null;
                if (layoutParams3 != null) {
                    ((LinearLayout.LayoutParams) layoutParams3).weight = 1.0f;
                }
                viewFindViewById.setLayoutParams(layoutParams);
            }
            AlertDialog alertDialog2 = this.this$0.alertDialog;
            if (alertDialog2 == null || (frameLayout = (FrameLayout) alertDialog2.findViewById(R.id.custom)) == null) {
                return;
            }
            frameLayout.setPadding(0, 0, 0, 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui.OplusShortcutUIManager$showKeyboardShortcuts$6, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass6 implements View.OnClickListener {
        public /* synthetic */ OplusShortcutUIManager this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.dismissKeyboardShortcuts();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui.OplusShortcutUIManager$showKeyboardShortcuts$7, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass7 implements DialogInterface.OnDismissListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusShortcutUIManager this$0;

        public /* synthetic */ AnonymousClass7(int i) {
            this.$r8$classId = i;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                        Log.d("SystemUi--KeyBoard", "OplusShortcutUIManager-->AlertDialog dismissed, updating state");
                    }
                    OplusShortcutUIManager oplusShortcutUIManager = this.this$0;
                    if (!oplusShortcutUIManager.dismissingForConfigChange) {
                        OplusOnDialogDismissListener oplusOnDialogDismissListener = oplusShortcutUIManager.dismissListener;
                        if (oplusOnDialogDismissListener != null) {
                            ((OplusShortcutDialogStarter.AnonymousClass2) oplusOnDialogDismissListener).onDialogDismissed();
                            break;
                        }
                    } else {
                        oplusShortcutUIManager.dismissingForConfigChange = false;
                        break;
                    }
                    break;
                default:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                        Log.d("SystemUi--KeyBoard", "OplusShortcutUIManager-->COUIBottomSheetDialog dismissed, updating state");
                    }
                    OplusShortcutUIManager oplusShortcutUIManager2 = this.this$0;
                    if (!oplusShortcutUIManager2.dismissingForConfigChange) {
                        OplusOnDialogDismissListener oplusOnDialogDismissListener2 = oplusShortcutUIManager2.dismissListener;
                        if (oplusOnDialogDismissListener2 != null) {
                            ((OplusShortcutDialogStarter.AnonymousClass2) oplusOnDialogDismissListener2).onDialogDismissed();
                            break;
                        }
                    } else {
                        oplusShortcutUIManager2.dismissingForConfigChange = false;
                        break;
                    }
                    break;
            }
        }
    }

    public OplusShortcutUIManager(Context context, OplusKeyboardShortcutsHelper oplusKeyboardShortcutsHelper, OplusShortcutKeventSymbolBuilder oplusShortcutKeventSymbolBuilder, OplusKeyboardShortcutsListMapper oplusKeyboardShortcutsListMapper) {
        this.context = context;
        this.keyboardShortcutsHelper = oplusKeyboardShortcutsHelper;
        this.shortcutKeventSymbolBuilder = oplusShortcutKeventSymbolBuilder;
        this.keyboardShortcutsListMapper = oplusKeyboardShortcutsListMapper;
    }

    public final void dismissKeyboardShortcuts() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", "OplusShortcutUIManager-->KeyboardShortcut dismiss");
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.couiBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
        }
        this.couiBottomSheetDialog = null;
        AlertDialog alertDialog = this.alertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.alertDialog = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onConfigurationChanged(android.content.res.Configuration r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui.OplusShortcutUIManager.onConfigurationChanged(android.content.res.Configuration):void");
    }

    public final void setOnDialogDismissListener(OplusOnDialogDismissListener oplusOnDialogDismissListener) {
        this.dismissListener = oplusOnDialogDismissListener;
    }

    public final void showKeyboardShortcuts(List<? extends OplusShortcutListItem> list, OplusDeviceLayoutConfig oplusDeviceLayoutConfig, int i) {
        BottomSheetBehavior<FrameLayout> behavior;
        COUIPanelContentLayout dragableLinearLayout;
        TextView textView;
        Object info;
        OplusKeyboardShortcutsDependencyInstance.INSTANCE.getOplusKeyboardShortcutsInstance().getKeyboardShortcutsGuideEx().dismissKeyboardShortcutsGuideForTablet();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("showKeyboardShortcuts, shortcutList size: ", list.size(), i, ", deviceId=", "OplusShortcutUIManager-->"));
        }
        this.lastShortcutList = list;
        this.lastKeyboardDeviceId = i;
        COUIThemeOverlay.getInstance().applyThemeOverlays(this.context);
        COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(this.context, R.style.Keyboard_Shortcuts_DefaultBottomSheetDialog);
        this.couiBottomSheetDialog = cOUIBottomSheetDialog;
        Window window = cOUIBottomSheetDialog.getWindow();
        int i2 = 0;
        if (window != null) {
            window.setNavigationBarColor(0);
        }
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.oplus_keyboard_shortcuts_tablet_list_layout, (ViewGroup) null);
        Configuration configuration = this.context.getResources().getConfiguration();
        int i3 = 1;
        if (this.lastOrientation == 0) {
            this.lastOrientation = configuration.orientation;
            this.nightMode = (configuration.uiMode & 48) == 32;
            this.mLastConfiguration = new Configuration(configuration);
        }
        int keyboardShortModel = OplusKeyboardShortcutsSettings.getKeyboardShortModel(this.context);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.keyboard_shortcuts_type);
        if (keyboardShortModel == -1) {
            textView2.setVisibility(8);
        } else if (keyboardShortModel == 1 || keyboardShortModel == 2) {
            textView2.setText(this.context.getString(keyboardShortModel == 1 ? R.string.keyboard_shortcut_item_current_keyboard_win : R.string.keyboard_shortcut_item_current_keyboard_mac));
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        int spanCount = oplusDeviceLayoutConfig.getSpanCount();
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewInflate.findViewById(R.id.rcl_keyboard_shortcuts);
        final OplusTabletShortcutAdapter oplusTabletShortcutAdapter = new OplusTabletShortcutAdapter(new OplusShortcutUIManager$showKeyboardShortcuts$adapter$1(), spanCount);
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(cOUIRecyclerView.getContext(), spanCount);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui.OplusShortcutUIManager.showKeyboardShortcuts.2
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i4) {
                if (oplusTabletShortcutAdapter.getItemViewType(i4) == 1) {
                    return gridLayoutManager.getSpanCount();
                }
                return 1;
            }
        });
        cOUIRecyclerView.setLayoutManager(gridLayoutManager);
        cOUIRecyclerView.setAdapter(oplusTabletShortcutAdapter);
        List<? extends OplusShortcutListItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (OplusShortcutListItem oplusShortcutListItem : list2) {
            if (oplusShortcutListItem instanceof OplusShortcutListItem.Group) {
                info = ((OplusShortcutListItem.Group) oplusShortcutListItem).getGroup();
            } else {
                if (!(oplusShortcutListItem instanceof OplusShortcutListItem.Shortcut)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                info = ((OplusShortcutListItem.Shortcut) oplusShortcutListItem).getInfo();
            }
            arrayList.add(info);
        }
        oplusTabletShortcutAdapter.setData(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.context);
        cOUIAlertDialogBuilder.setView(viewInflate);
        this.alertDialog = cOUIAlertDialogBuilder.create();
        boolean z = oplusDeviceLayoutConfig.isFoldOpenNavigationLayout || this.context.getResources().getConfiguration().orientation == 2;
        if (z) {
            COUIBottomSheetDialog cOUIBottomSheetDialog2 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog2 != null) {
                Resources resources = this.context.getResources();
                cOUIBottomSheetDialog2.setWidth(resources != null ? (int) resources.getDimension(R.dimen.keyboard_shortcuts_width) : -1);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog3 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog3 != null) {
                cOUIBottomSheetDialog3.setContentView(viewInflate);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog4 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog4 != null && (textView = (TextView) cOUIBottomSheetDialog4.findViewById(R.id.keyboard_shortcuts_scroll_title_view)) != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                marginLayoutParams.topMargin = (int) this.context.getResources().getDimension(R.dimen.keyboard_shortcuts_scroll_title_layout_margin_top);
                textView.setLayoutParams(marginLayoutParams);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog5 = this.couiBottomSheetDialog;
            ImageView dragView = (cOUIBottomSheetDialog5 == null || (dragableLinearLayout = cOUIBottomSheetDialog5.getDragableLinearLayout()) == null) ? null : dragableLinearLayout.getDragView();
            if (dragView != null) {
                dragView.setVisibility(8);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog6 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog6 != null) {
                cOUIBottomSheetDialog6.setCanceledOnTouchOutside(false);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog7 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog7 != null && (behavior = cOUIBottomSheetDialog7.getBehavior()) != null) {
                behavior.setDraggable(false);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog8 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog8 != null) {
                Window window2 = cOUIBottomSheetDialog8.getWindow();
                View decorView = window2 != null ? window2.getDecorView() : null;
                OnBackInvokedDispatcher onBackInvokedDispatcher = cOUIBottomSheetDialog8.getOnBackInvokedDispatcher();
                OplusShortcutUIManager$showKeyboardShortcuts$4$1 oplusShortcutUIManager$showKeyboardShortcuts$4$1 = new OplusShortcutUIManager$showKeyboardShortcuts$4$1();
                oplusShortcutUIManager$showKeyboardShortcuts$4$1.$dialog = cOUIBottomSheetDialog8;
                VarHandle.storeStoreFence();
                OplusNavBarUtils.invokedCallback(decorView, onBackInvokedDispatcher, oplusShortcutUIManager$showKeyboardShortcuts$4$1);
                AnonymousClass7 anonymousClass7 = new AnonymousClass7(i3);
                anonymousClass7.this$0 = this;
                VarHandle.storeStoreFence();
                cOUIBottomSheetDialog8.setOnDismissListener(anonymousClass7);
            }
        } else {
            AlertDialog alertDialog = this.alertDialog;
            if (alertDialog != null) {
                alertDialog.setCanceledOnTouchOutside(false);
            }
            LinearLayout linearLayout = viewInflate instanceof LinearLayout ? (LinearLayout) viewInflate : null;
            if (linearLayout != null) {
                linearLayout.setPadding((int) this.context.getResources().getDimension(R.dimen.keyboard_shortcuts_alert_dialog_padding_start), (int) this.context.getResources().getDimension(R.dimen.keyboard_shortcuts_scroll_title_layout_padding_top), (int) this.context.getResources().getDimension(R.dimen.keyboard_shortcuts_alert_dialog__padding_end), linearLayout.getPaddingBottom());
            }
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog9 = this.couiBottomSheetDialog;
        Window window3 = cOUIBottomSheetDialog9 != null ? cOUIBottomSheetDialog9.getWindow() : null;
        if (!z) {
            AlertDialog alertDialog2 = this.alertDialog;
            window3 = alertDialog2 != null ? alertDialog2.getWindow() : null;
        }
        if (window3 != null) {
            window3.setType(2008);
        }
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.keyboard_shortcuts_button);
        if (textView3 != null) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6();
            anonymousClass6.this$0 = this;
            VarHandle.storeStoreFence();
            textView3.setOnClickListener(anonymousClass6);
        }
        AlertDialog alertDialog3 = this.alertDialog;
        if (alertDialog3 != null) {
            AnonymousClass7 anonymousClass72 = new AnonymousClass7(i2);
            anonymousClass72.this$0 = this;
            VarHandle.storeStoreFence();
            alertDialog3.setOnDismissListener(anonymousClass72);
        }
        if (z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                Log.d("SystemUi--KeyBoard", "OplusShortcutUIManager-->couiBottomSheetDialog show");
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog10 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog10 != null) {
                cOUIBottomSheetDialog10.show();
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", "OplusShortcutUIManager-->mBottomAlertDialog show");
        }
        AlertDialog alertDialog4 = this.alertDialog;
        if (alertDialog4 != null) {
            alertDialog4.show();
        }
        cOUIAlertDialogBuilder.updateViewAfterShown();
        AlertDialog alertDialog5 = this.alertDialog;
        if (alertDialog5 != null) {
            AnonymousClass10 anonymousClass10 = new AnonymousClass10();
            anonymousClass10.this$0 = this;
            VarHandle.storeStoreFence();
            alertDialog5.setOnShowListener(anonymousClass10);
        }
    }
}
