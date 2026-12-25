package com.android.systemui.theme;

import android.content.om.FabricatedOverlay;
import android.content.om.OverlayIdentifier;
import android.content.om.OverlayManagerTransaction;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ThemeOverlayApplier$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ThemeOverlayApplier f$0;
    public /* synthetic */ Map f$1;
    public /* synthetic */ FabricatedOverlay[] f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ Set f$4;
    public /* synthetic */ ThemeOverlayController$$ExternalSyntheticLambda3 f$5;

    @Override // java.lang.Runnable
    public final void run() {
        ThemeOverlayApplier themeOverlayApplier = this.f$0;
        Map map = this.f$1;
        FabricatedOverlay[] fabricatedOverlayArr = this.f$2;
        int i = this.f$3;
        Set set = this.f$4;
        ThemeOverlayController$$ExternalSyntheticLambda3 themeOverlayController$$ExternalSyntheticLambda3 = this.f$5;
        boolean z = ThemeOverlayApplier.DEBUG;
        themeOverlayApplier.getClass();
        HashSet hashSet = new HashSet(ThemeOverlayApplier.THEME_CATEGORIES);
        Stream stream = hashSet.stream();
        ThemeOverlayApplier$$ExternalSyntheticLambda1 themeOverlayApplier$$ExternalSyntheticLambda1 = new ThemeOverlayApplier$$ExternalSyntheticLambda1();
        themeOverlayApplier$$ExternalSyntheticLambda1.f$0 = themeOverlayApplier;
        VarHandle.storeStoreFence();
        Set set2 = (Set) stream.map(themeOverlayApplier$$ExternalSyntheticLambda1).collect(Collectors.toSet());
        ArrayList arrayList = new ArrayList();
        ThemeOverlayApplier$$ExternalSyntheticLambda2 themeOverlayApplier$$ExternalSyntheticLambda2 = new ThemeOverlayApplier$$ExternalSyntheticLambda2();
        themeOverlayApplier$$ExternalSyntheticLambda2.f$0 = themeOverlayApplier;
        themeOverlayApplier$$ExternalSyntheticLambda2.f$1 = arrayList;
        VarHandle.storeStoreFence();
        set2.forEach(themeOverlayApplier$$ExternalSyntheticLambda2);
        Stream stream2 = arrayList.stream();
        ThemeOverlayApplier$$ExternalSyntheticLambda3 themeOverlayApplier$$ExternalSyntheticLambda3 = new ThemeOverlayApplier$$ExternalSyntheticLambda3(0);
        themeOverlayApplier$$ExternalSyntheticLambda3.f$0 = themeOverlayApplier;
        VarHandle.storeStoreFence();
        Stream streamFilter = stream2.filter(themeOverlayApplier$$ExternalSyntheticLambda3);
        ThemeOverlayApplier$$ExternalSyntheticLambda3 themeOverlayApplier$$ExternalSyntheticLambda32 = new ThemeOverlayApplier$$ExternalSyntheticLambda3(1);
        themeOverlayApplier$$ExternalSyntheticLambda32.f$0 = hashSet;
        VarHandle.storeStoreFence();
        Stream streamFilter2 = streamFilter.filter(themeOverlayApplier$$ExternalSyntheticLambda32);
        ThemeOverlayApplier$$ExternalSyntheticLambda3 themeOverlayApplier$$ExternalSyntheticLambda33 = new ThemeOverlayApplier$$ExternalSyntheticLambda3(2);
        themeOverlayApplier$$ExternalSyntheticLambda33.f$0 = map;
        VarHandle.storeStoreFence();
        List<Pair> list = (List) streamFilter2.filter(themeOverlayApplier$$ExternalSyntheticLambda33).filter(new ThemeOverlayApplier$$ExternalSyntheticLambda6()).map(new ThemeOverlayApplier$$ExternalSyntheticLambda7()).collect(Collectors.toList());
        OverlayManagerTransaction.Builder transactionBuilder = themeOverlayApplier.getTransactionBuilder();
        HashSet hashSet2 = new HashSet();
        if (fabricatedOverlayArr != null) {
            for (FabricatedOverlay fabricatedOverlay : fabricatedOverlayArr) {
                hashSet2.add(fabricatedOverlay.getIdentifier());
                transactionBuilder.registerFabricatedOverlay(fabricatedOverlay);
            }
        }
        for (Pair pair : list) {
            OverlayIdentifier overlayIdentifier = new OverlayIdentifier((String) pair.second);
            themeOverlayApplier.setEnabled(transactionBuilder, overlayIdentifier, (String) pair.first, i, set, false, hashSet2.contains(overlayIdentifier));
        }
        for (String str : ThemeOverlayApplier.THEME_CATEGORIES) {
            ArrayMap arrayMap = (ArrayMap) map;
            if (arrayMap.containsKey(str)) {
                OverlayIdentifier overlayIdentifier2 = (OverlayIdentifier) arrayMap.get(str);
                themeOverlayApplier.setEnabled(transactionBuilder, overlayIdentifier2, str, i, set, true, hashSet2.contains(overlayIdentifier2));
            }
        }
        try {
            themeOverlayApplier.mOverlayManager.commit(transactionBuilder.build());
            Log.d("ThemeOverlayApplier", "Executing onComplete runnable");
            themeOverlayApplier.mMainExecutor.execute(themeOverlayController$$ExternalSyntheticLambda3);
        } catch (IllegalStateException | SecurityException e) {
            Log.e("ThemeOverlayApplier", "setEnabled failed", e);
        }
    }
}
