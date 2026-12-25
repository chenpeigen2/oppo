package com.coui.appcompat.poplist;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import com.android.systemui.R;
import com.coui.appcompat.poplist.PreciseClickHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIClickSelectMenu {
    public boolean mEnable;
    public PreciseClickHelper mHelper;
    public final InputMethodManager mInputManager;
    public PreciseClickHelper.OnPreciseClickListener mListener;
    public final COUIPopupListWindow mPopup;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.COUIClickSelectMenu$1, reason: invalid class name */
    public final class AnonymousClass1 implements PreciseClickHelper.OnPreciseClickListener {
        public /* synthetic */ COUIClickSelectMenu this$0;

        @Override // com.coui.appcompat.poplist.PreciseClickHelper.OnPreciseClickListener
        public final void onClick(View view, int i, int i2) throws Resources.NotFoundException {
            COUIClickSelectMenu cOUIClickSelectMenu = this.this$0;
            PreciseClickHelper.OnPreciseClickListener onPreciseClickListener = cOUIClickSelectMenu.mListener;
            if (onPreciseClickListener != null) {
                onPreciseClickListener.onClick(view, i, i2);
            }
            InputMethodManager inputMethodManager = cOUIClickSelectMenu.mInputManager;
            if (inputMethodManager == null || !inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0)) {
                if (cOUIClickSelectMenu.mEnable) {
                    cOUIClickSelectMenu.mPopup.show(i, i2, view, false);
                    return;
                }
                return;
            }
            int integer = view.getContext().getResources().getInteger(R.integer.support_menu_click_select_time);
            COUIClickSelectMenu$1$$ExternalSyntheticLambda0 cOUIClickSelectMenu$1$$ExternalSyntheticLambda0 = new COUIClickSelectMenu$1$$ExternalSyntheticLambda0();
            cOUIClickSelectMenu$1$$ExternalSyntheticLambda0.f$0 = this;
            cOUIClickSelectMenu$1$$ExternalSyntheticLambda0.f$1 = view;
            cOUIClickSelectMenu$1$$ExternalSyntheticLambda0.f$2 = i;
            cOUIClickSelectMenu$1$$ExternalSyntheticLambda0.f$3 = i2;
            VarHandle.storeStoreFence();
            view.postDelayed(cOUIClickSelectMenu$1$$ExternalSyntheticLambda0, integer);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.COUIClickSelectMenu$2, reason: invalid class name */
    public final class AnonymousClass2 implements PopupWindow.OnDismissListener {
        public /* synthetic */ COUIClickSelectMenu this$0;

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
        }
    }

    public COUIClickSelectMenu(Context context, View view) {
        this.mEnable = true;
        COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(context);
        this.mPopup = cOUIPopupListWindow;
        if (view != null) {
            cOUIPopupListWindow.setAnchorView(view);
        }
        this.mInputManager = (InputMethodManager) context.getSystemService("input_method");
    }

    public COUIPopupListWindow getPopup() {
        return this.mPopup;
    }

    public final void registerForClickSelectItems(View view, ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return;
        }
        COUIPopupListWindow cOUIPopupListWindow = this.mPopup;
        cOUIPopupListWindow.setItemList(arrayList);
        view.setClickable(true);
        view.setLongClickable(true);
        cOUIPopupListWindow.setAnchorView(view);
        PreciseClickHelper preciseClickHelper = this.mHelper;
        if (preciseClickHelper != null && preciseClickHelper.getTargetView() == view) {
            Log.w("COUIClickSelectMenu", "ItemView is same, no need to create PreciseClickHelper");
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHelper = new PreciseClickHelper(view, anonymousClass1);
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z) {
        COUIPopupListWindow cOUIPopupListWindow;
        if (!this.mEnable || (cOUIPopupListWindow = this.mPopup) == null) {
            return;
        }
        cOUIPopupListWindow.setEnableAddExtraWidth(z);
    }

    public void setHelperEnabled(boolean z) {
        PreciseClickHelper preciseClickHelper = this.mHelper;
        if (preciseClickHelper != null) {
            this.mEnable = z;
            if (z) {
                preciseClickHelper.setup();
            } else {
                preciseClickHelper.unSet();
            }
        }
    }

    @Deprecated
    public void setMaxShowItemCount(int i) {
        COUIPopupListWindow cOUIPopupListWindow = this.mPopup;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.setMaxShowItemCount(i);
        }
    }

    public void setMenuShowStateListener(COUIContextMenu$MenuShowStateListener cOUIContextMenu$MenuShowStateListener) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPopup.setOnDismissListener(anonymousClass2);
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mPopup.setOnItemClickListener(onItemClickListener);
    }

    public void setOnPreciseClickListener(PreciseClickHelper.OnPreciseClickListener onPreciseClickListener) {
        this.mListener = onPreciseClickListener;
    }

    public void setPopupShow(View view) throws Resources.NotFoundException {
        if (this.mEnable) {
            this.mPopup.show(Integer.MIN_VALUE, Integer.MIN_VALUE, view, false);
        }
    }

    public void setPopupState(boolean z) throws Resources.NotFoundException {
        COUIPopupListWindow cOUIPopupListWindow = this.mPopup;
        if (!z || !this.mEnable) {
            cOUIPopupListWindow.dismiss();
            return;
        }
        View view = cOUIPopupListWindow.mAnchorView;
        if (view != null) {
            cOUIPopupListWindow.show(view, false);
        }
    }

    public void setSubMenuItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mPopup.setSubMenuClickListener(onItemClickListener);
    }

    public COUIClickSelectMenu(Context context) {
        this(context, null);
    }
}
