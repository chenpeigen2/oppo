package com.android.systemui.usb;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.hardware.usb.IUsbManager;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbDevice;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.util.Log;
import com.android.internal.app.AbstractMultiProfilePagerAdapter;
import com.android.internal.app.IntentForwarderActivity;
import com.android.internal.app.ResolverActivity;
import com.android.internal.app.ResolverListAdapter;
import com.android.internal.app.chooser.DisplayResolveInfo;
import com.android.internal.app.chooser.TargetInfo;
import com.android.settingslib.oplus.IntentUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.usb.UsbResolverActivityEx;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class UsbResolverActivity extends ResolverActivity {
    public UsbAccessory mAccessory;
    public UsbDevice mDevice;
    public UsbDisconnectedReceiver mDisconnectedReceiver;
    public ResolveInfo mForwardResolveInfo;
    public Intent mOtherProfileIntent;
    public UsbResolverActivityEx mUsbEx;

    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        ArrayList parcelableArrayListExtra;
        boolean hasAudioCapture;
        ArrayList parcelableArrayListExtra2;
        if (FeatureOption.isGameMlbbSupport()) {
            LogUtil.i(LogUtil.TAG_COMMON, "UsbResolverActivity", "ignore show usb dialog for MLBB version");
            super_onCreate(bundle);
            finish();
            return;
        }
        UsbResolverActivityEx usbResolverActivityEx = (UsbResolverActivityEx) DependencyEx.sDependency.createNewInstance(UsbResolverActivityEx.class);
        this.mUsbEx = usbResolverActivityEx;
        if (usbResolverActivityEx.shouldBlockDialog(getApplicationContext())) {
            LogUtil.i(LogUtil.TAG_COMMON, "UsbResolverActivity", "ignore show usb dialog for shouldBlockDialog");
            super_onCreate(bundle);
            finish();
            return;
        }
        getWindow().addSystemFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        Intent intent = getIntent();
        Parcelable parcelableExtra = IntentUtils.getParcelableExtra(intent, "android.intent.extra.INTENT");
        if (!(parcelableExtra instanceof Intent)) {
            super_onCreate(bundle);
            Log.w("UsbResolverActivity", "Target is not an intent: " + parcelableExtra);
            finish();
            return;
        }
        Intent intent2 = (Intent) parcelableExtra;
        try {
            parcelableArrayListExtra = intent.getParcelableArrayListExtra("rlist");
        } catch (Exception e) {
            Log.d("IntentUtils", "getBundleExtra: " + e.getMessage());
            parcelableArrayListExtra = null;
        }
        ArrayList arrayList = new ArrayList(parcelableArrayListExtra);
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("onCreate rList.size: ");
            sb.append(arrayList.size());
            sb.append(",IntentUtils.getParcelableArrayListExtra: ");
            try {
                parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("rlist");
            } catch (Exception e2) {
                Log.d("IntentUtils", "getBundleExtra: " + e2.getMessage());
                parcelableArrayListExtra2 = null;
            }
            sb.append(parcelableArrayListExtra2);
            LogUtil.d(LogUtil.TAG_COMMON, "UsbResolverActivity", sb.toString());
        }
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        this.mForwardResolveInfo = null;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ResolveInfo resolveInfo = (ResolveInfo) it.next();
            if (LogUtil.getNormalDebug()) {
                StringBuilder sb2 = new StringBuilder("onCreate ri.resolvePackageName: ");
                sb2.append(resolveInfo.resolvePackageName);
                sb2.append(",ri.activityInfo: ");
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo == null) {
                    activityInfo = null;
                }
                sb2.append(activityInfo);
                LogUtil.d(LogUtil.TAG_COMMON, "UsbResolverActivity", sb2.toString());
            }
            this.mUsbEx.setOcarComponent(resolveInfo, intent2);
            if (resolveInfo.getComponentInfo().name.equals(IntentForwarderActivity.FORWARD_INTENT_TO_MANAGED_PROFILE)) {
                this.mForwardResolveInfo = resolveInfo;
            } else if (UserHandle.getUserId(resolveInfo.activityInfo.applicationInfo.uid) != UserHandle.myUserId()) {
                it.remove();
                arrayList2.add(resolveInfo);
            }
        }
        UsbDevice usbDevice = (UsbDevice) IntentUtils.getParcelableExtra(intent2, "device");
        this.mDevice = usbDevice;
        if (usbDevice != null) {
            this.mDisconnectedReceiver = new UsbDisconnectedReceiver((Activity) this, this.mDevice);
            hasAudioCapture = this.mDevice.getHasAudioCapture();
        } else {
            UsbAccessory usbAccessory = (UsbAccessory) IntentUtils.getParcelableExtra(intent2, AFConstants.EXTRA_ACCESSORY);
            this.mAccessory = usbAccessory;
            if (usbAccessory == null) {
                super_onCreate(bundle);
                Log.e("UsbResolverActivity", "no device or accessory");
                finish();
                return;
            }
            this.mDisconnectedReceiver = new UsbDisconnectedReceiver((Activity) this, this.mAccessory);
            hasAudioCapture = false;
        }
        if (this.mForwardResolveInfo != null) {
            if (arrayList2.size() > 1) {
                Intent intent3 = new Intent(intent);
                this.mOtherProfileIntent = intent3;
                intent3.putParcelableArrayListExtra("rlist", arrayList2);
            } else {
                Intent intent4 = new Intent();
                this.mOtherProfileIntent = intent4;
                intent4.setComponent(ComponentName.unflattenFromString(getResources().getString(R.string.duration_days_shortest)));
                this.mOtherProfileIntent.putExtra("rinfo", (Parcelable) arrayList2.get(0));
                UsbDevice usbDevice2 = this.mDevice;
                if (usbDevice2 != null) {
                    this.mOtherProfileIntent.putExtra("device", usbDevice2);
                }
                UsbAccessory usbAccessory2 = this.mAccessory;
                if (usbAccessory2 != null) {
                    this.mOtherProfileIntent.putExtra(AFConstants.EXTRA_ACCESSORY, usbAccessory2);
                }
            }
        }
        getIntent().putExtra("is_audio_capture_device", hasAudioCapture);
        CharSequence text = getResources().getText(R.string.config_defaultSmartspaceService);
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb3 = new StringBuilder("onCreate target: ");
            sb3.append(intent2);
            sb3.append(",size: ");
            sb3.append(arrayList.size());
            sb3.append(",title: ");
            sb3.append((Object) text);
            sb3.append(",mUsbEx.getInfo: ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_COMMON, "UsbResolverActivity", sb3, this.mUsbEx.getInfo() == null);
        }
        if (this.mUsbEx.getInfo() == null) {
            super.onCreate(bundle, intent2, text, (Intent[]) null, arrayList, true);
            return;
        }
        onTargetSelected(new DisplayResolveInfo(this.mUsbEx.getIntentInInfo(), this.mUsbEx.getInfo(), this.mUsbEx.getIntentInInfo(), (ResolverListAdapter.ResolveInfoPresentationGetter) null), true);
        super_onCreate(bundle);
        finish();
    }

    public final void onDestroy() {
        UsbDisconnectedReceiver usbDisconnectedReceiver = this.mDisconnectedReceiver;
        if (usbDisconnectedReceiver != null) {
            unregisterReceiver(usbDisconnectedReceiver);
        }
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("onDestroy multiProfilePagerAdapter.getCount= ");
            AbstractMultiProfilePagerAdapter abstractMultiProfilePagerAdapter = ((ResolverActivity) this).mMultiProfilePagerAdapter;
            sb.append(abstractMultiProfilePagerAdapter != null ? Integer.valueOf(abstractMultiProfilePagerAdapter.getCount()) : null);
            LogUtil.d(LogUtil.TAG_COMMON, "UsbResolverActivity", sb.toString());
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onTargetSelected(TargetInfo targetInfo, boolean z) {
        ResolveInfo resolveInfo;
        ResolveInfo resolveInfo2 = targetInfo.getResolveInfo();
        if (this.mUsbEx.getInfo() != null) {
            resolveInfo2 = this.mUsbEx.getInfo();
        }
        if (this.mUsbEx.getInfo() == null && resolveInfo2 == (resolveInfo = this.mForwardResolveInfo)) {
            startActivityAsUser(this.mOtherProfileIntent, (Bundle) null, UserHandle.of(resolveInfo.targetUserId));
            return true;
        }
        try {
            IUsbManager iUsbManagerAsInterface = IUsbManager.Stub.asInterface(ServiceManager.getService("usb"));
            ActivityInfo activityInfo = resolveInfo2.activityInfo;
            String str = activityInfo.packageName;
            int i = activityInfo.applicationInfo.uid;
            int iMyUserId = UserHandle.myUserId();
            UsbDevice usbDevice = this.mDevice;
            if (usbDevice != null) {
                iUsbManagerAsInterface.grantDevicePermission(usbDevice, str, i, false);
                UsbDevice usbDevice2 = this.mDevice;
                if (z) {
                    iUsbManagerAsInterface.setDevicePackage(usbDevice2, resolveInfo2.activityInfo.packageName, iMyUserId);
                } else {
                    iUsbManagerAsInterface.setDevicePackage(usbDevice2, (String) null, iMyUserId);
                }
            } else {
                UsbAccessory usbAccessory = this.mAccessory;
                if (usbAccessory != null) {
                    iUsbManagerAsInterface.grantAccessoryPermission(usbAccessory, str, i);
                    UsbAccessory usbAccessory2 = this.mAccessory;
                    if (z) {
                        iUsbManagerAsInterface.setAccessoryPackage(usbAccessory2, resolveInfo2.activityInfo.packageName, iMyUserId);
                    } else {
                        iUsbManagerAsInterface.setAccessoryPackage(usbAccessory2, (String) null, iMyUserId);
                    }
                }
            }
            this.mUsbEx.startOcarActivity(this, iMyUserId);
            try {
                targetInfo.startAsUser(this, (Bundle) null, UserHandle.of(iMyUserId));
            } catch (ActivityNotFoundException e) {
                Log.e("UsbResolverActivity", "startActivity failed", e);
            }
        } catch (RemoteException e2) {
            Log.e("UsbResolverActivity", "onIntentSelected failed", e2);
        }
        return true;
    }

    public final boolean shouldShowTabs() {
        return false;
    }
}
