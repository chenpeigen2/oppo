package com.android.systemui.statusbar.phone.ui;

import android.annotation.Nullable;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.collection.MutableIntObjectMap;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.R;
import com.android.systemui.demomode.DemoModeCommandReceiver;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.StatusIconDisplayable;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.phone.DemoStatusIcons;
import com.android.systemui.statusbar.phone.OplusStatusIconStateSaver;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileUiAdapter;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconsBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernStatusBarMobileView;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import com.android.systemui.statusbar.pipeline.wifi.ui.WifiUiAdapter;
import com.android.systemui.statusbar.pipeline.wifi.ui.view.ModernStatusBarWifiView;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.LocationBasedWifiViewModel;
import com.android.systemui.util.Assert;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class IconManager implements DemoModeCommandReceiver {
    public final CoroutineScope mAppScope;
    public final Map mBindableIcons;
    public final ArrayList mBlockList;
    public final Context mContext;
    public StatusBarIconController mController;
    public DemoStatusIcons mDemoStatusIcons;
    public final boolean mDemoable;
    public final ViewGroup mGroup;
    public int mIconSize;
    public OplusStatusIconStateSaver mIconStateSaver;
    public boolean mIsInDemoMode;
    public final KairosNetwork mKairosNetwork;
    public final StatusBarLocation mLocation;
    public final MobileContextProvider mMobileContextProvider;
    public final Lazy mMobileIconsViewModel;
    public final Lazy mMobileUiAdapterKairos;
    public boolean mShouldLog;
    public final LocationBasedWifiViewModel mWifiViewModel;

    public IconManager(ViewGroup viewGroup, StatusBarLocation statusBarLocation, WifiUiAdapter wifiUiAdapter, MobileUiAdapter mobileUiAdapter, Lazy lazy, MobileContextProvider mobileContextProvider, KairosNetwork kairosNetwork, CoroutineScope coroutineScope) {
        new MutableIntObjectMap((Object) null);
        this.mBindableIcons = new HashMap();
        this.mShouldLog = false;
        this.mDemoable = true;
        this.mBlockList = new ArrayList();
        this.mIconStateSaver = null;
        this.mGroup = viewGroup;
        this.mMobileContextProvider = mobileContextProvider;
        Context context = viewGroup.getContext();
        this.mContext = context;
        this.mLocation = statusBarLocation;
        this.mKairosNetwork = kairosNetwork;
        this.mAppScope = coroutineScope;
        this.mIconSize = context.getResources().getDimensionPixelSize(R.dimen.status_bar_icon_size_sp);
        Lazy mobileIconsViewModel = mobileUiAdapter.getMobileIconsViewModel();
        this.mMobileIconsViewModel = mobileIconsViewModel;
        MobileIconsBinder.bind(viewGroup, (MobileIconsViewModel) mobileIconsViewModel.get());
        this.mMobileUiAdapterKairos = lazy;
        this.mWifiViewModel = wifiUiAdapter.bindGroup(viewGroup, statusBarLocation);
    }

    public final StatusIconDisplayable addHolder(int i, String str, boolean z, StatusBarIconHolder statusBarIconHolder) {
        if (this.mBlockList.contains(str)) {
            z = true;
        }
        boolean z2 = z;
        int type = statusBarIconHolder.getType();
        if (type == 0) {
            StatusBarIcon icon = statusBarIconHolder.getIcon();
            StatusBarIconView statusBarIconViewOnCreateStatusBarIconView = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusStatusBarIconControllerEx().onCreateStatusBarIconView(this.mContext, str, z2);
            statusBarIconViewOnCreateStatusBarIconView.set(icon);
            this.mGroup.addView(statusBarIconViewOnCreateStatusBarIconView, i, onCreateLayoutParams(icon.shape));
            return statusBarIconViewOnCreateStatusBarIconView;
        }
        StatusBarLocation statusBarLocation = this.mLocation;
        if (type != 3) {
            if (type == 4) {
                Context context = this.mContext;
                LocationBasedWifiViewModel locationBasedWifiViewModel = this.mWifiViewModel;
                ModernStatusBarWifiView modernStatusBarWifiViewConstructAndBind = ModernStatusBarWifiView.constructAndBind(context, str, locationBasedWifiViewModel, statusBarLocation);
                this.mGroup.addView(modernStatusBarWifiViewConstructAndBind, i, onCreateLayoutParams(StatusBarIcon.Shape.WRAP_CONTENT));
                if (this.mIsInDemoMode) {
                    this.mDemoStatusIcons.addModernWifiView(locationBasedWifiViewModel);
                }
                return modernStatusBarWifiViewConstructAndBind;
            }
            if (type != 5) {
                return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusNetworkSpeedControllerEx().addHolder(i, str, this.mGroup, statusBarIconHolder, z2);
            }
            StatusBarIconHolder.BindableIconHolder bindableIconHolder = (StatusBarIconHolder.BindableIconHolder) statusBarIconHolder;
            this.mBindableIcons.put(bindableIconHolder.getSlot(), bindableIconHolder);
            ModernStatusBarView modernStatusBarViewCreateAndBind = bindableIconHolder.getInitializer().createAndBind(this.mContext);
            this.mGroup.addView(modernStatusBarViewCreateAndBind, i, onCreateLayoutParams(StatusBarIcon.Shape.WRAP_CONTENT));
            if (this.mIsInDemoMode) {
                this.mDemoStatusIcons.addBindableIcon(bindableIconHolder);
            }
            return modernStatusBarViewCreateAndBind;
        }
        int tag = statusBarIconHolder.getTag();
        Context context2 = this.mContext;
        MobileContextProvider mobileContextProvider = this.mMobileContextProvider;
        Context mobileContextForSub = mobileContextProvider.getMobileContextForSub(tag, context2);
        Lazy lazy = this.mMobileIconsViewModel;
        ModernStatusBarMobileView modernStatusBarMobileViewConstructAndBind = ModernStatusBarMobileView.constructAndBind(mobileContextForSub, ((MobileIconsViewModel) lazy.get()).getLogger(), str, ((MobileIconsViewModel) lazy.get()).viewModelForSub(tag, statusBarLocation));
        this.mGroup.addView(modernStatusBarMobileViewConstructAndBind, i, onCreateLayoutParams(StatusBarIcon.Shape.WRAP_CONTENT));
        if (this.mIsInDemoMode) {
            Context mobileContextForSub2 = mobileContextProvider.getMobileContextForSub(tag, this.mContext);
            MobileViewLogger logger = ((MobileIconsViewModel) lazy.get()).getLogger();
            DemoStatusIcons demoStatusIcons = this.mDemoStatusIcons;
            demoStatusIcons.getClass();
            Log.d("DemoStatusIcons", "addModernMobileView (subId=" + tag + ")");
            ModernStatusBarMobileView modernStatusBarMobileViewConstructAndBind2 = ModernStatusBarMobileView.constructAndBind(mobileContextForSub2, logger, "mobile", ((MobileIconsViewModel) demoStatusIcons.mMobileIconsViewModel.get()).viewModelForSub(tag, demoStatusIcons.mLocation));
            demoStatusIcons.mModernMobileViews.add(modernStatusBarMobileViewConstructAndBind2);
            demoStatusIcons.addView(modernStatusBarMobileViewConstructAndBind2, demoStatusIcons.getChildCount(), new LinearLayout.LayoutParams(-2, demoStatusIcons.mIconSize));
        }
        return modernStatusBarMobileViewConstructAndBind;
    }

    public DemoStatusIcons createDemoStatusIcons() {
        LinearLayout linearLayout = (LinearLayout) this.mGroup;
        int i = this.mIconSize;
        DemoStatusIcons demoStatusIcons = new DemoStatusIcons(linearLayout.getContext());
        demoStatusIcons.mModernMobileViews = new ArrayList();
        new MutableIntObjectMap((Object) null);
        demoStatusIcons.mStatusIcons = linearLayout;
        demoStatusIcons.mIconSize = i;
        demoStatusIcons.mColor = DarkIconDispatcher.DEFAULT_ICON_TINT;
        demoStatusIcons.mContrastColor = -16777216;
        demoStatusIcons.mMobileIconsViewModel = this.mMobileIconsViewModel;
        demoStatusIcons.mLocation = this.mLocation;
        if (linearLayout instanceof StatusIconContainer) {
            demoStatusIcons.setShouldRestrictIcons(((StatusIconContainer) linearLayout).mShouldRestrictIcons);
        } else {
            demoStatusIcons.setShouldRestrictIcons(false);
        }
        demoStatusIcons.setLayoutParams(linearLayout.getLayoutParams());
        demoStatusIcons.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        demoStatusIcons.setOrientation(linearLayout.getOrientation());
        demoStatusIcons.setGravity(16);
        ViewGroup viewGroup = (ViewGroup) linearLayout.getParent();
        viewGroup.addView(demoStatusIcons, viewGroup.indexOfChild(linearLayout));
        VarHandle.storeStoreFence();
        return demoStatusIcons;
    }

    public void destroy() {
        this.mGroup.removeAllViews();
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(String str, Bundle bundle) {
        if (this.mDemoable) {
            this.mDemoStatusIcons.dispatchDemoCommand(str, bundle);
        }
    }

    public void exitDemoMode() {
        DemoStatusIcons demoStatusIcons = this.mDemoStatusIcons;
        ((ViewGroup) demoStatusIcons.getParent()).removeView(demoStatusIcons);
        this.mDemoStatusIcons = null;
    }

    public int getDisplayId() {
        return this.mGroup.getContext().getDisplayId();
    }

    public OplusStatusIconStateSaver getIconStateSaver() {
        if (this.mIconStateSaver == null) {
            this.mIconStateSaver = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusStatusBarIconControllerEx().createIconStateSaver();
        }
        return this.mIconStateSaver;
    }

    public String getTag() {
        return this.mLocation.toString();
    }

    public LinearLayout.LayoutParams onCreateLayoutParams(StatusBarIcon.Shape shape) {
        return new LinearLayout.LayoutParams(shape == StatusBarIcon.Shape.FIXED_SPACE ? this.mIconSize : -2, this.mIconSize);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        DemoStatusIcons demoStatusIcons = this.mDemoStatusIcons;
        if (demoStatusIcons != null) {
            demoStatusIcons.onDemoModeFinished();
            exitDemoMode();
            this.mIsInDemoMode = false;
        }
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        this.mIsInDemoMode = true;
        if (this.mDemoStatusIcons == null) {
            DemoStatusIcons demoStatusIconsCreateDemoStatusIcons = createDemoStatusIcons();
            this.mDemoStatusIcons = demoStatusIconsCreateDemoStatusIcons;
            demoStatusIconsCreateDemoStatusIcons.addModernWifiView(this.mWifiViewModel);
            Iterator it = this.mBindableIcons.values().iterator();
            while (it.hasNext()) {
                this.mDemoStatusIcons.addBindableIcon((StatusBarIconHolder.BindableIconHolder) it.next());
            }
        }
        this.mDemoStatusIcons.onDemoModeStarted();
    }

    public abstract void onIconAdded(int i, String str, boolean z, StatusBarIconHolder statusBarIconHolder);

    public void onRemoveIcon(int i) {
        if (this.mIsInDemoMode) {
            DemoStatusIcons demoStatusIcons = this.mDemoStatusIcons;
            StatusIconDisplayable statusIconDisplayable = (StatusIconDisplayable) this.mGroup.getChildAt(i);
            demoStatusIcons.getClass();
            ModernStatusBarMobileView modernStatusBarMobileView = null;
            if (statusIconDisplayable.getSlot().equals("wifi")) {
                if (statusIconDisplayable instanceof ModernStatusBarWifiView) {
                    Log.d("DemoStatusIcons", "onRemoveIcon: removing modern wifi view");
                    demoStatusIcons.removeView(demoStatusIcons.mModernWifiView);
                    demoStatusIcons.mModernWifiView = null;
                }
            } else if (statusIconDisplayable instanceof ModernStatusBarMobileView) {
                ModernStatusBarMobileView modernStatusBarMobileView2 = (ModernStatusBarMobileView) statusIconDisplayable;
                ArrayList arrayList = demoStatusIcons.mModernMobileViews;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    ModernStatusBarMobileView modernStatusBarMobileView3 = (ModernStatusBarMobileView) obj;
                    if (modernStatusBarMobileView3.getSubId() == modernStatusBarMobileView2.getSubId()) {
                        modernStatusBarMobileView = modernStatusBarMobileView3;
                        break;
                    }
                }
                if (modernStatusBarMobileView != null) {
                    demoStatusIcons.removeView(modernStatusBarMobileView);
                    demoStatusIcons.mModernMobileViews.remove(modernStatusBarMobileView);
                }
            }
        }
        this.mGroup.removeViewAt(i);
    }

    public void onSetIcon(int i, StatusBarIcon statusBarIcon) {
        View childAt = this.mGroup.getChildAt(i);
        if (!(childAt instanceof StatusBarIconView)) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "onSetIcon: return");
            return;
        }
        StatusBarIconView statusBarIconView = (StatusBarIconView) childAt;
        ViewGroup.LayoutParams layoutParams = statusBarIconView.getLayoutParams();
        LinearLayout.LayoutParams layoutParamsOnCreateLayoutParams = onCreateLayoutParams(statusBarIcon.shape);
        if (((ViewGroup.LayoutParams) layoutParamsOnCreateLayoutParams).width != layoutParams.width || ((ViewGroup.LayoutParams) layoutParamsOnCreateLayoutParams).height != layoutParams.height) {
            statusBarIconView.setLayoutParams(layoutParamsOnCreateLayoutParams);
        }
        statusBarIconView.set(statusBarIcon);
    }

    public void setBlockList(@Nullable List<String> list) {
        Assert.isMainThread();
        this.mBlockList.clear();
        this.mBlockList.addAll(list);
        StatusBarIconController statusBarIconController = this.mController;
        if (statusBarIconController != null) {
            StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
            statusBarIconControllerImpl.removeIconGroup(this);
            statusBarIconControllerImpl.addIconGroup(this);
        }
    }

    public void setController(StatusBarIconController statusBarIconController) {
        this.mController = statusBarIconController;
    }

    public void setShouldLog(boolean z) {
        this.mShouldLog = z;
    }
}
