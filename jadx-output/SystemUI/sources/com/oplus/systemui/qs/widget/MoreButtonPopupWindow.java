package com.oplus.systemui.qs.widget;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.util.LargeScreenUtils;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.systemui.qs.OplusQSFooterImpl;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon;
import com.oplus.systemui.util.ScreenUtils;
import com.oplus.util.OplusContextUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.OnePlusQsColorUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MoreButtonPopupWindow extends COUIPopupListWindow {
    private static final String ACTION_MYDEVICE_HOME_PAGE = "com.oplus.mydevices.ACTION_DEVICE_CARD_HOME_ACTIVITY";
    private static final String ACTION_QS_CENTER_SETTINGS_PAGE = "com.oplus.notificationmanager.action.QS_CENTER_SHOW";
    public static final Companion Companion = new Companion();
    private static final String FSG_NUM_PKG_MAX_STRING = "99+";
    private static final String HAS_OPEN = "true";
    private static final String HIDE_DEVICE = "false";
    private static final String KEY_SEPARATE_MODE = "key_separate_mode";
    private static final String QS_DEVICE_SPACE = "qs_device_space";
    private static final String QS_SETTINGS_HAS_OPEN = "qs_settings_has_open";
    private static final String SHOW_DEVICE = "true";
    private static final String TAG = "MoreButtonPopupWindow";
    private View editButton;
    private View fgsButton;
    private final Context mContext;
    private List<PopupListItem> mCustomList;
    public boolean mDeviceShow;
    private TextView mMyDeviceTitle;
    private final OplusFgsManagerController mOplusFgsManagerController;
    private final ShadeViewController mShadeViewController;
    private final OplusQSFooterImpl mView;
    private View moreIcon;
    private View myDeviceLayout;
    private final NotificationDependOnCommon notificationDependOnCommon;
    private final OplusQSActivityStarter oplusQSActivityStarter;
    private View outSwitchButton;
    private final QSPanelController qsPanelController;
    private View redDotView;
    private final OplusSeparateNotificationAndQSState separateNotificationAndQSState;
    private View settingsView;
    private CentralSurfaces statusBar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MoreButtonPopupWindow(Context context, OplusFgsManagerController oplusFgsManagerController, OplusQSFooterImpl oplusQSFooterImpl, ShadeViewController shadeViewController, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, NotificationDependOnCommon notificationDependOnCommon, OplusQSActivityStarter oplusQSActivityStarter, QSPanelController qSPanelController) {
        super(context);
        this.mContext = context;
        this.mOplusFgsManagerController = oplusFgsManagerController;
        this.mView = oplusQSFooterImpl;
        this.mShadeViewController = shadeViewController;
        this.separateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.notificationDependOnCommon = notificationDependOnCommon;
        this.oplusQSActivityStarter = oplusQSActivityStarter;
        this.qsPanelController = qSPanelController;
        this.mDeviceShow = true;
        setInputMethodMode(2);
        this.statusBar = (CentralSurfaces) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.oplus_more_menu_item_devices, (ViewGroup) null);
        this.myDeviceLayout = viewInflate;
        this.mMyDeviceTitle = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.popup_list_window_item_title) : null;
        this.editButton = LayoutInflater.from(context).inflate(R.layout.oplus_more_menu_item_edit, (ViewGroup) null);
        this.outSwitchButton = LayoutInflater.from(context).inflate(R.layout.oplus_more_menu_item_media_out_switch, (ViewGroup) null);
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.oplus_more_menu_item_qs_cc_setting, (ViewGroup) null);
        this.settingsView = viewInflate2;
        this.redDotView = viewInflate2 != null ? viewInflate2.findViewById(R.id.qs_settings_little_red_dot) : null;
        this.fgsButton = LayoutInflater.from(context).inflate(R.layout.oplus_more_menu_item_fgs, (ViewGroup) null);
        this.moreIcon = oplusQSFooterImpl.findViewById(R.id.more_button_icon);
        boolean zShouldShowEditOption = LargeScreenUtils.shouldShowEditOption(context.getResources());
        View view = this.editButton;
        int i = 8;
        if (view != null) {
            view.setVisibility(zShouldShowEditOption ? 0 : 8);
        }
        if (zShouldShowEditOption) {
            View view2 = this.editButton;
            TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.popup_list_window_item_title) : null;
            if (textView != null) {
                textView.setSelected(true);
            }
        }
        View view3 = this.outSwitchButton;
        if (view3 != null) {
            if (OsBinderCacheUtils.getCurrentUserId() == 0) {
                QSFeatureOption.INSTANCE.getClass();
                if (!QSFeatureOption.isMediaShowSupport) {
                    i = 0;
                }
            }
            view3.setVisibility(i);
        }
        if (OsBinderCacheUtils.getCurrentUserId() == 0) {
            QSFeatureOption.INSTANCE.getClass();
            if (!QSFeatureOption.isMediaShowSupport) {
                View view4 = this.outSwitchButton;
                TextView textView2 = view4 != null ? (TextView) view4.findViewById(R.id.popup_list_window_item_title) : null;
                if (textView2 != null) {
                    textView2.setSelected(true);
                }
            }
        }
        FeatureOption.INSTANCE.getClass();
        String str = FeatureOption.isExpRegion() ? "false" : "true";
        String stringForUser = Settings.Secure.getStringForUser(context.getContentResolver(), QS_DEVICE_SPACE, -2);
        this.mDeviceShow = (stringForUser != null ? stringForUser : str).equals("true");
        updateDevice();
        MoreButtonPopupWindow$updateClick$1 moreButtonPopupWindow$updateClick$1 = new MoreButtonPopupWindow$updateClick$1();
        moreButtonPopupWindow$updateClick$1.this$0 = this;
        VarHandle.storeStoreFence();
        setOnItemClickListener(moreButtonPopupWindow$updateClick$1);
        initList$1();
        setIsAdaptiveFontSize(true);
        QSFeatureOption.INSTANCE.getClass();
        if (!QSFeatureOption.isDisableBGBlurNonAnim) {
            setUseBackgroundBlur(true, AnimLevel.MID_END);
        }
        setDismissWhenWindowSizeChange(false);
    }

    public final int[] getMeasureXYOffset(View view, boolean z) {
        int statusBarHeight = z ? ScreenUtils.getStatusBarHeight(this.mContext) : 0;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new int[]{DeviceUtil.isRtl() ? iArr[0] : statusBarHeight + ((view.getResources().getDisplayMetrics().widthPixels - iArr[0]) - view.getWidth()), view.getHeight() + iArr[1]};
    }

    public final void initList$1() {
        ArrayList arrayList = new ArrayList();
        this.mCustomList = arrayList;
        PopupListItem.Builder builder = new PopupListItem.Builder();
        View view = this.editButton;
        if (view != null && view.getVisibility() == 0) {
            builder.setItemType(2).setCustomItemView(this.editButton);
            arrayList.add(builder.build());
        }
        View view2 = this.outSwitchButton;
        if (view2 != null && view2.getVisibility() == 0) {
            builder.reset();
            builder.setItemType(2).setCustomItemView(this.outSwitchButton);
            arrayList.add(builder.build());
        }
        View view3 = this.myDeviceLayout;
        if (view3 != null && view3.getVisibility() == 0) {
            builder.reset();
            builder.setItemType(2).setCustomItemView(this.myDeviceLayout);
            arrayList.add(builder.build());
        }
        View view4 = this.settingsView;
        if (view4 != null && view4.getVisibility() == 0) {
            builder.reset();
            builder.setItemType(2).setCustomItemView(this.settingsView);
            arrayList.add(builder.build());
        }
        View view5 = this.fgsButton;
        if (view5 != null && view5.getVisibility() == 0) {
            builder.reset();
            builder.setItemType(2).setCustomItemView(this.fgsButton);
            arrayList.add(builder.build());
        }
        setItemList(this.mCustomList);
    }

    public final boolean isDevicePanelLandSpace() {
        return DeviceUtil.isLandscape(this.mContext) && !DeviceUtil.shouldUseLargeFoldConfig(this.mContext.getResources());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateDevice() {
        /*
            r5 = this;
            android.view.View r0 = r5.myDeviceLayout
            if (r0 == 0) goto L16
            com.oplusos.systemui.common.feature.FeatureOption r1 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isSupportMyDevice()
            if (r1 == 0) goto L11
            r1 = 0
            goto L13
        L11:
            r1 = 8
        L13:
            r0.setVisibility(r1)
        L16:
            android.widget.TextView r0 = r5.mMyDeviceTitle
            if (r0 == 0) goto L51
            android.content.Context r1 = r5.mContext
            r2 = 2131955651(0x7f130fc3, float:1.9547835E38)
            java.lang.String r1 = r1.getString(r2)
            boolean r2 = r5.isDevicePanelLandSpace()
            if (r2 == 0) goto L2a
            goto L4e
        L2a:
            boolean r2 = r5.mDeviceShow
            android.content.Context r3 = r5.mContext
            r4 = 0
            if (r2 == 0) goto L41
            if (r3 == 0) goto L3f
            r2 = 2131955680(0x7f130fe0, float:1.9547894E38)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r1 = r3.getString(r2, r1)
            goto L4e
        L3f:
            r1 = r4
            goto L4e
        L41:
            if (r3 == 0) goto L3f
            r2 = 2131955712(0x7f131000, float:1.954796E38)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r1 = r3.getString(r2, r1)
        L4e:
            r0.setText(r1)
        L51:
            android.widget.TextView r5 = r5.mMyDeviceTitle
            if (r5 == 0) goto L59
            r0 = 1
            r5.setSelected(r0)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.widget.MoreButtonPopupWindow.updateDevice():void");
    }

    public final void updateFsg(int i, boolean z) {
        View view = this.fgsButton;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
        View view2 = this.fgsButton;
        TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.fgs_number) : null;
        String strValueOf = i >= 100 ? FSG_NUM_PKG_MAX_STRING : String.valueOf(i);
        GradientDrawable gradientDrawable = (GradientDrawable) (textView != null ? textView.getBackground() : null);
        ScrimUtil.isLowGaussianLevel(this.mContext, false);
        if (i == 0) {
            gradientDrawable.setColor(OplusContextUtil.getAttrColor(this.mContext, R.attr.couiColorHintNeutral));
        } else {
            FlavorTwoFeatureOption.INSTANCE.getClass();
            gradientDrawable.setColor((FlavorTwoFeatureOption.isFlavorTwoDeviceExp() && OnePlusQsColorUtil.INSTANCE.getEnableTwoToneTheme()) ? this.mContext.getColor(R.color.oneplus_two_tone_std_bright_accent_color_low_gaussian) : QSFragmentHelper.getInstance().getActiveColorWithDarkMode(this.mContext));
        }
        textView.setBackground(gradientDrawable);
        textView.setText(strValueOf);
        initList$1();
    }

    public final void updateRedDotView(boolean z) {
        View view = this.redDotView;
        if (view != null) {
            view.setVisibility(z ? 8 : 0);
        }
    }
}
