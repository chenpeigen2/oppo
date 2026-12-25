package com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.oplus.content.OplusIntent;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLAdapterItem;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.BreenoScanObjectFunction;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.ScanDocumentFunction;
import java.util.ArrayList;
import oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction.AlipayHealthCodeQuickFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickFunctionManager {
    public static final QuickFunctionManager INSTANCE = new QuickFunctionManager();

    public final ItemInfo getItemInfoOfQuickFunction(Context context, int i) {
        if (i == 0) {
            return new WeChatPayQuickFunction(context).asItemInfo();
        }
        if (i == 1) {
            return new WeChatScanQuickFunction(context).asItemInfo();
        }
        if (i == 2) {
            return new AlipayPayCodeQuickFunction(context).asItemInfo();
        }
        if (i != 3) {
            return null;
        }
        return new AlipayScanQuickFunction(context).asItemInfo();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final Drawable getQuickFunctionIcon(Context context, String str) {
        if (!TextUtils.isEmpty(str) && str != null) {
            switch (str.hashCode()) {
                case -1889503225:
                    if (str.equals(TTWorkQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        return new TTWorkQuickFunction(context).getQFIcon();
                    }
                    break;
                case -1746099724:
                    if (str.equals(ScanDocumentFunction.QUICK_FUNCTION_FAKE_CLASSNAME_SCAN_DOCUMENT)) {
                        return new ScanDocumentFunction(context).getQFIcon();
                    }
                    break;
                case -1109393575:
                    if (str.equals(AmapTaxiQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        return new AmapTaxiQuickFunction(context).getQFIcon();
                    }
                    break;
                case -623847848:
                    if (str.equals(BreenoScanObjectFunction.QUICK_FUNCTION_FAKE_CLASSNAME_SCAN_OBJECT)) {
                        return new BreenoScanObjectFunction(context).getQFIcon();
                    }
                    break;
                case -437402007:
                    if (str.equals(AlipayScanQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME_ALIPAY_SCAN)) {
                        return new AlipayScanQuickFunction(context).getQFIcon();
                    }
                    break;
                case -404895797:
                    if (str.equals(BaiduTaxiQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        return new BaiduTaxiQuickFunction(context).getQFIcon();
                    }
                    break;
                case 125469491:
                    if (str.equals(BaiduBusQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        return new BaiduBusQuickFunction(context).getQFIcon();
                    }
                    break;
                case 212992282:
                    if (str.equals(WeChatPayQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_PAY)) {
                        return new WeChatPayQuickFunction(context).getQFIcon();
                    }
                    break;
                case 733215876:
                    if (str.equals(AlipayHealthCodeQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        return new AlipayHealthCodeQuickFunction(context).getQFIcon();
                    }
                    break;
                case 855682622:
                    if (str.equals("qf.fake.className.alipay_pay")) {
                        return new AlipayPayCodeQuickFunction(context).getQFIcon();
                    }
                    break;
                case 934027749:
                    if (str.equals(AmapBusQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        return new AmapBusQuickFunction(context).getQFIcon();
                    }
                    break;
                case 1114033933:
                    if (str.equals(WeChatScanQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_SCAN)) {
                        return new WeChatScanQuickFunction(context).getQFIcon();
                    }
                    break;
                case 1604389521:
                    if (str.equals(AlipayTrafficQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME_ALIPAY_SCAN)) {
                        return new AlipayTrafficQuickFunction(context).getQFIcon();
                    }
                    break;
                case 1655761263:
                    if (str.equals(WeChatTrafficQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_TRAFFIC)) {
                        return WeChatTrafficQuickFunction.Companion.getInstance(context).getQFIcon();
                    }
                    break;
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final Intent getQuickFunctionIntent(Context context, String str) {
        Intent handleStartIntent = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1889503225:
                    if (str.equals(TTWorkQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        handleStartIntent = new TTWorkQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case -1746099724:
                    if (str.equals(ScanDocumentFunction.QUICK_FUNCTION_FAKE_CLASSNAME_SCAN_DOCUMENT)) {
                        handleStartIntent = new ScanDocumentFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case -1109393575:
                    if (str.equals(AmapTaxiQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        handleStartIntent = new AmapTaxiQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case -623847848:
                    if (str.equals(BreenoScanObjectFunction.QUICK_FUNCTION_FAKE_CLASSNAME_SCAN_OBJECT)) {
                        handleStartIntent = new BreenoScanObjectFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case -437402007:
                    if (str.equals(AlipayScanQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME_ALIPAY_SCAN)) {
                        handleStartIntent = new AlipayScanQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case -404895797:
                    if (str.equals(BaiduTaxiQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        handleStartIntent = new BaiduTaxiQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case 125469491:
                    if (str.equals(BaiduBusQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        handleStartIntent = new BaiduBusQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case 212992282:
                    if (str.equals(WeChatPayQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_PAY)) {
                        handleStartIntent = new WeChatPayQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case 733215876:
                    if (str.equals(AlipayHealthCodeQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        handleStartIntent = new AlipayHealthCodeQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case 855682622:
                    if (str.equals("qf.fake.className.alipay_pay")) {
                        handleStartIntent = new AlipayPayCodeQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case 934027749:
                    if (str.equals(AmapBusQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME)) {
                        handleStartIntent = new AmapBusQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case 1114033933:
                    if (str.equals(WeChatScanQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_SCAN)) {
                        handleStartIntent = new WeChatScanQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case 1604389521:
                    if (str.equals(AlipayTrafficQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME_ALIPAY_SCAN)) {
                        handleStartIntent = new AlipayTrafficQuickFunction(context).getHandleStartIntent();
                        break;
                    }
                    break;
                case 1655761263:
                    if (str.equals(WeChatTrafficQuickFunction.QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_TRAFFIC)) {
                        handleStartIntent = WeChatTrafficQuickFunction.Companion.getInstance(context).getHandleStartIntent();
                        break;
                    }
                    break;
            }
        }
        if (handleStartIntent != null) {
            OplusIntent.setOplusFlags(handleStartIntent, 2048);
        }
        return handleStartIntent;
    }

    public final ItemInfo[] getQuickFunctionItemInfoArray(Context context) {
        return new ItemInfo[]{new AmapTaxiQuickFunction(context).asItemInfo(), new AmapBusQuickFunction(context).asItemInfo(), new BaiduTaxiQuickFunction(context).asItemInfo(), new BaiduBusQuickFunction(context).asItemInfo(), new TTWorkQuickFunction(context).asItemInfo()};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getQuickFunctionLabel(android.content.Context r1, java.lang.String r2) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction.QuickFunctionManager.getQuickFunctionLabel(android.content.Context, java.lang.String):java.lang.String");
    }

    public final ItemInfo getTrafficQuickFunctionItem(Context context) {
        return WeChatTrafficQuickFunction.Companion.getInstance(context).asItemInfo();
    }

    public final ArrayList<FpQLAdapterItem> loadRecommendAdapters(Context context) {
        ArrayList<FpQLAdapterItem> arrayList = new ArrayList<>();
        FpQLAdapterItem.Companion companion = FpQLAdapterItem.Companion;
        arrayList.add(companion.asRecommend());
        ItemInfo itemInfoAsItemInfo = new BreenoScanObjectFunction(context).asItemInfo();
        if (itemInfoAsItemInfo != null) {
            FpQLAdapterItem fpQLAdapterItemAsApp = companion.asApp(itemInfoAsItemInfo);
            fpQLAdapterItemAsApp.setAdapterViewType(1);
            arrayList.add(fpQLAdapterItemAsApp);
        }
        ItemInfo itemInfoAsItemInfo2 = new ScanDocumentFunction(context).asItemInfo();
        if (itemInfoAsItemInfo2 != null) {
            FpQLAdapterItem fpQLAdapterItemAsApp2 = companion.asApp(itemInfoAsItemInfo2);
            fpQLAdapterItemAsApp2.setAdapterViewType(1);
            arrayList.add(fpQLAdapterItemAsApp2);
        }
        ItemInfo itemInfoAsItemInfo3 = new WeChatPayQuickFunction(context).asItemInfo();
        if (itemInfoAsItemInfo3 != null) {
            FpQLAdapterItem fpQLAdapterItemAsApp3 = companion.asApp(itemInfoAsItemInfo3);
            fpQLAdapterItemAsApp3.setAdapterViewType(1);
            arrayList.add(fpQLAdapterItemAsApp3);
        }
        ItemInfo itemInfoAsItemInfo4 = new WeChatScanQuickFunction(context).asItemInfo();
        if (itemInfoAsItemInfo4 != null) {
            FpQLAdapterItem fpQLAdapterItemAsApp4 = companion.asApp(itemInfoAsItemInfo4);
            fpQLAdapterItemAsApp4.setAdapterViewType(1);
            arrayList.add(fpQLAdapterItemAsApp4);
        }
        ItemInfo itemInfoAsItemInfo5 = WeChatTrafficQuickFunction.Companion.getInstance(context).asItemInfo();
        if (itemInfoAsItemInfo5 != null) {
            FpQLAdapterItem fpQLAdapterItemAsApp5 = companion.asApp(itemInfoAsItemInfo5);
            fpQLAdapterItemAsApp5.setAdapterViewType(1);
            arrayList.add(fpQLAdapterItemAsApp5);
        }
        ItemInfo itemInfoAsItemInfo6 = new AlipayPayCodeQuickFunction(context).asItemInfo();
        if (itemInfoAsItemInfo6 != null) {
            FpQLAdapterItem fpQLAdapterItemAsApp6 = companion.asApp(itemInfoAsItemInfo6);
            fpQLAdapterItemAsApp6.setAdapterViewType(1);
            arrayList.add(fpQLAdapterItemAsApp6);
        }
        ItemInfo itemInfoAsItemInfo7 = new AlipayScanQuickFunction(context).asItemInfo();
        if (itemInfoAsItemInfo7 != null) {
            FpQLAdapterItem fpQLAdapterItemAsApp7 = companion.asApp(itemInfoAsItemInfo7);
            fpQLAdapterItemAsApp7.setAdapterViewType(1);
            arrayList.add(fpQLAdapterItemAsApp7);
        }
        ItemInfo itemInfoAsItemInfo8 = new AlipayTrafficQuickFunction(context).asItemInfo();
        if (itemInfoAsItemInfo8 != null) {
            FpQLAdapterItem fpQLAdapterItemAsApp8 = companion.asApp(itemInfoAsItemInfo8);
            fpQLAdapterItemAsApp8.setAdapterViewType(1);
            arrayList.add(fpQLAdapterItemAsApp8);
        }
        return arrayList;
    }

    public final void releaseMinTrafficQuickFunction(Context context) {
        WeChatTrafficQuickFunction.Companion.getInstance(context).release();
    }

    public final void startTrafficQuickFunction(Context context) {
        WeChatTrafficQuickFunction.Companion.getInstance(context).go();
    }
}
