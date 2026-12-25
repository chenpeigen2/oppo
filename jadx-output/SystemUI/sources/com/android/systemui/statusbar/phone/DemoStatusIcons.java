package com.android.systemui.statusbar.phone;

import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.R;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.StatusIconDisplayable;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernStatusBarMobileView;
import com.android.systemui.statusbar.pipeline.wifi.ui.view.ModernStatusBarWifiView;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.LocationBasedWifiViewModel;
import com.oplus.systemui.aod.bitmoji.triggers.ZenModeTrigger;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DemoStatusIcons extends StatusIconContainer implements DemoMode, DarkIconDispatcher.DarkReceiver {
    public int mColor;
    public int mContrastColor;
    public boolean mDemoMode;
    public int mIconSize;
    public StatusBarLocation mLocation;
    public Lazy mMobileIconsViewModel;
    public ArrayList mModernMobileViews;
    public ModernStatusBarWifiView mModernWifiView;
    public LinearLayout mStatusIcons;

    public final void addBindableIcon(StatusBarIconHolder.BindableIconHolder bindableIconHolder) {
        addView(bindableIconHolder.getInitializer().createAndBind(((LinearLayout) this).mContext), new LinearLayout.LayoutParams(-2, this.mIconSize));
    }

    public final void addModernWifiView(LocationBasedWifiViewModel locationBasedWifiViewModel) {
        Log.d("DemoStatusIcons", "addModernDemoWifiView: ");
        ModernStatusBarWifiView modernStatusBarWifiViewConstructAndBind = ModernStatusBarWifiView.constructAndBind(((LinearLayout) this).mContext, "wifi", locationBasedWifiViewModel, this.mLocation);
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= getChildCount()) {
                break;
            }
            if (getChildAt(i) instanceof ModernStatusBarMobileView) {
                childCount = i;
                break;
            }
            i++;
        }
        this.mModernWifiView = modernStatusBarWifiViewConstructAndBind;
        modernStatusBarWifiViewConstructAndBind.setStaticDrawableColor(this.mColor, this.mContrastColor);
        addView(modernStatusBarWifiViewConstructAndBind, childCount, new LinearLayout.LayoutParams(-2, this.mIconSize));
    }

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("status");
        return arrayList;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(String str, Bundle bundle) {
        String string = bundle.getString("volume");
        if (string != null) {
            updateSlot(string.equals("vibrate") ? R.drawable.stat_sys_ringer_vibrate : 0, "volume", false);
        }
        String string2 = bundle.getString(ZenModeTrigger.TRIGGER_ID);
        if (string2 != null) {
            updateSlot(string2.equals("dnd") ? R.drawable.stat_sys_dnd : 0, ZenModeTrigger.TRIGGER_ID, false);
        }
        String string3 = bundle.getString("bluetooth");
        if (string3 != null) {
            updateSlot(string3.equals("connected") ? R.drawable.stat_sys_data_bluetooth_connected : 0, "bluetooth", false);
        }
        String string4 = bundle.getString("location");
        if (string4 != null) {
            updateSlot(string4.equals("show") ? PhoneStatusBarPolicy.LOCATION_STATUS_ICON_ID : 0, "location", false);
        }
        String string5 = bundle.getString("alarm");
        if (string5 != null) {
            updateSlot(string5.equals("show") ? R.drawable.stat_sys_alarm : 0, "alarm_clock", false);
        }
        String string6 = bundle.getString("tty");
        if (string6 != null) {
            updateSlot(string6.equals("show") ? R.drawable.stat_sys_tty_mode : 0, "tty", false);
        }
        String string7 = bundle.getString("mute");
        if (string7 != null) {
            updateSlot(string7.equals("show") ? android.R.drawable.stat_notify_call_mute : 0, "mute", false);
        }
        String string8 = bundle.getString("speakerphone");
        if (string8 != null) {
            updateSlot(string8.equals("show") ? android.R.drawable.stat_sys_speakerphone : 0, "speakerphone", false);
        }
        String string9 = bundle.getString("cast");
        if (string9 != null) {
            updateSlot(string9.equals("show") ? R.drawable.stat_sys_cast : 0, "cast", false);
        }
        String string10 = bundle.getString("hotspot");
        if (string10 != null) {
            updateSlot(string10.equals("show") ? R.drawable.stat_sys_hotspot : 0, "hotspot", false);
        }
        OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusDemoStatusIconsEx().dispatchDemoCommand(str, bundle, this);
    }

    public int getDemoIconContrastTint() {
        return this.mContrastColor;
    }

    public int getDemoIconHeightPx() {
        return this.mIconSize;
    }

    public int getDemoIconTint() {
        return this.mColor;
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public final void onDarkChanged(ArrayList arrayList, float f, int i) {
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public final void onDarkChangedWithContrast(ArrayList arrayList, int i, int i2) {
        setColor(i, i2);
        ModernStatusBarWifiView modernStatusBarWifiView = this.mModernWifiView;
        if (modernStatusBarWifiView != null) {
            modernStatusBarWifiView.onDarkChangedWithContrast(arrayList, i, i2);
        }
        ArrayList arrayList2 = this.mModernMobileViews;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            ((ModernStatusBarMobileView) obj).onDarkChangedWithContrast(arrayList, i, i2);
        }
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        this.mDemoMode = false;
        this.mStatusIcons.setVisibility(0);
        this.mModernMobileViews.clear();
        setVisibility(8);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        this.mDemoMode = true;
        this.mStatusIcons.setVisibility(8);
        setVisibility(0);
    }

    public final void setColor(int i, int i2) {
        this.mColor = i;
        this.mContrastColor = i2;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            StatusIconDisplayable statusIconDisplayable = (StatusIconDisplayable) getChildAt(i3);
            statusIconDisplayable.setStaticDrawableColor(this.mColor, this.mContrastColor);
            statusIconDisplayable.setDecorColor(this.mColor);
        }
    }

    public final void updateSlot(int i, String str, boolean z) {
        if (this.mDemoMode) {
            String packageName = ((LinearLayout) this).mContext.getPackageName();
            int i2 = 0;
            while (true) {
                if (i2 >= getChildCount()) {
                    i2 = -1;
                    break;
                }
                View childAt = getChildAt(i2);
                if (childAt instanceof StatusBarIconView) {
                    StatusBarIconView statusBarIconView = (StatusBarIconView) childAt;
                    if (str.equals(statusBarIconView.getTag())) {
                        if (i != 0) {
                            StatusBarIcon statusBarIcon = statusBarIconView.getStatusBarIcon();
                            statusBarIcon.visible = true;
                            statusBarIcon.icon = Icon.createWithResource(statusBarIcon.icon.getResPackage(), i);
                            statusBarIconView.set(statusBarIcon);
                            statusBarIconView.updateDrawable(true);
                            if (i == 0) {
                                return;
                            }
                            if (!z) {
                                statusBarIconView.setIsIconColorable(true);
                                return;
                            } else {
                                statusBarIconView.setIsIconColorable(false);
                                statusBarIconView.setImageTintList(null);
                                return;
                            }
                        }
                    }
                }
                i2++;
            }
            if (i == 0) {
                if (i2 != -1) {
                    removeViewAt(i2);
                    return;
                }
                return;
            }
            StatusBarIcon statusBarIcon2 = new StatusBarIcon(packageName, UserHandle.SYSTEM, i, 0, 0, "Demo", StatusBarIcon.Type.SystemIcon);
            statusBarIcon2.visible = true;
            StatusBarIconView statusBarIconView2 = new StatusBarIconView(getContext(), str, null, false);
            statusBarIconView2.setTag(str);
            statusBarIconView2.set(statusBarIcon2);
            statusBarIconView2.setStaticDrawableColor(this.mColor);
            statusBarIconView2.setDecorColor(this.mColor);
            if (i != 0) {
                if (z) {
                    statusBarIconView2.setIsIconColorable(false);
                    statusBarIconView2.setImageTintList(null);
                } else {
                    statusBarIconView2.setIsIconColorable(true);
                }
            }
            addView(statusBarIconView2, 0, new LinearLayout.LayoutParams(-2, this.mIconSize));
        }
    }
}
