package com.oplus.pantanal.seedling.update;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ISeedlingDataUpdate {
    static /* synthetic */ void updateAllCardData$default(ISeedlingDataUpdate iSeedlingDataUpdate, SeedlingCard seedlingCard, String str, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, INegativeFeedbackCallback iNegativeFeedbackCallback, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: updateAllCardData");
            return;
        }
        if ((i2 & 4) != 0) {
            jSONObject = null;
        }
        if ((i2 & 8) != 0) {
            seedlingCardOptions = null;
        }
        if ((i2 & 16) != 0) {
            i = 1;
        }
        if ((i2 & 32) != 0) {
            iNegativeFeedbackCallback = null;
        }
        iSeedlingDataUpdate.updateAllCardData(seedlingCard, str, jSONObject, seedlingCardOptions, i, iNegativeFeedbackCallback);
    }

    static /* synthetic */ void updateData$default(ISeedlingDataUpdate iSeedlingDataUpdate, SeedlingCard seedlingCard, String str, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, INegativeFeedbackCallback iNegativeFeedbackCallback, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: updateData");
            return;
        }
        if ((i2 & 4) != 0) {
            jSONObject = null;
        }
        if ((i2 & 8) != 0) {
            seedlingCardOptions = null;
        }
        if ((i2 & 16) != 0) {
            i = 1;
        }
        if ((i2 & 32) != 0) {
            iNegativeFeedbackCallback = null;
        }
        iSeedlingDataUpdate.updateData(seedlingCard, str, jSONObject, seedlingCardOptions, i, iNegativeFeedbackCallback);
    }

    void updateAllCardData(SeedlingCard seedlingCard, String str, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, INegativeFeedbackCallback iNegativeFeedbackCallback);

    void updateAllCardData(SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions);

    void updateData(SeedlingCard seedlingCard, String str, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, INegativeFeedbackCallback iNegativeFeedbackCallback);

    void updateData(SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DefaultImpls {
    }

    static /* synthetic */ void updateAllCardData$default(ISeedlingDataUpdate iSeedlingDataUpdate, SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: updateAllCardData");
            return;
        }
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            seedlingCardOptions = null;
        }
        iSeedlingDataUpdate.updateAllCardData(seedlingCard, jSONObject, seedlingCardOptions);
    }

    static /* synthetic */ void updateData$default(ISeedlingDataUpdate iSeedlingDataUpdate, SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: updateData");
            return;
        }
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            seedlingCardOptions = null;
        }
        iSeedlingDataUpdate.updateData(seedlingCard, jSONObject, seedlingCardOptions);
    }
}
