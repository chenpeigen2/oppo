package com.oplus.systemui.notification.row.menupanel.overlay;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.util.SeparateModeHelper;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuPopupPresenter {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OverlayMenuPopupPresenter";
    private final Context context;
    private View menuAnchorView;
    public int menuContentWidth;
    private COUIPopupListWindow popupMenu;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OverlayMenuPopupPresenter(Context context) {
        this.context = context;
        this.menuContentWidth = context.getResources().getDimensionPixelOffset(R.dimen.notification_popup_menu_width);
    }

    public final void dismiss(boolean z) {
        this.menuAnchorView = null;
        COUIPopupListWindow cOUIPopupListWindow = this.popupMenu;
        if (z) {
            if (cOUIPopupListWindow != null) {
                cOUIPopupListWindow.dismiss();
            }
        } else if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.forceDismiss();
        }
        this.popupMenu = null;
    }

    public final void onConfigChanged() {
        this.menuContentWidth = this.context.getResources().getDimensionPixelOffset(R.dimen.notification_popup_menu_width);
    }

    public final void prepare(ViewGroup viewGroup, Rect rect, List<? extends PopupListItem> list, OverlayMenuAnchorHelper overlayMenuAnchorHelper, Function1 function1, Function0 function0) {
        COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(this.context);
        cOUIPopupListWindow.setWindowLayoutType(2020);
        cOUIPopupListWindow.setInputMethodMode(2);
        cOUIPopupListWindow.setNeedOffsetWhenSetWindowType(SeparateModeHelper.INSTANCE.getSeparateMode());
        cOUIPopupListWindow.setDismissWhenLayoutChange(false);
        cOUIPopupListWindow.setEnableAddExtraWidth(false);
        if (!ScrimUtil.isLowGaussianLevel(this.context, false)) {
            cOUIPopupListWindow.setUseBackgroundBlur(true);
        }
        cOUIPopupListWindow.setItemList(list);
        View view = new View(this.context);
        view.setAlpha(0.0f);
        overlayMenuAnchorHelper.updateAnchorPosition(viewGroup, view, rect);
        this.menuAnchorView = view;
        OverlayMenuPopupPresenter$prepare$1$1 overlayMenuPopupPresenter$prepare$1$1 = new OverlayMenuPopupPresenter$prepare$1$1();
        overlayMenuPopupPresenter$prepare$1$1.$onItemClick = function1;
        VarHandle.storeStoreFence();
        cOUIPopupListWindow.setOnItemClickListener(overlayMenuPopupPresenter$prepare$1$1);
        OverlayMenuPopupPresenter$prepare$1$2 overlayMenuPopupPresenter$prepare$1$2 = new OverlayMenuPopupPresenter$prepare$1$2();
        overlayMenuPopupPresenter$prepare$1$2.$onPopupDismissed = function0;
        VarHandle.storeStoreFence();
        cOUIPopupListWindow.setOnDismissListener(overlayMenuPopupPresenter$prepare$1$2);
        this.popupMenu = cOUIPopupListWindow;
    }

    public final void show(Rect rect, ViewGroup viewGroup, int i, OverlayMenuAnchorHelper overlayMenuAnchorHelper) {
        View view = this.menuAnchorView;
        COUIPopupListWindow cOUIPopupListWindow = this.popupMenu;
        if (view == null || cOUIPopupListWindow == null) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, "show: missing anchor or popup", null, 8);
            return;
        }
        cOUIPopupListWindow.setMenuWidth(this.menuContentWidth);
        try {
            ReflectionUtils.setValue(COUIPopupListWindow.class, cOUIPopupListWindow, "mPopupMaxWidth", Integer.valueOf(this.menuContentWidth));
            Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (overlayMenuAnchorHelper.showAtAbove(rect, i)) {
            cOUIPopupListWindow.show(view, true);
        } else {
            cOUIPopupListWindow.show(view, false);
        }
    }
}
