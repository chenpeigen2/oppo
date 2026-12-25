package com.oplus.systemui.plugins.qs.customize.data.repo;

import android.text.TextUtils;
import com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler;
import com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig;
import com.oplus.systemui.statusbar.phone.OplusOnePartProvider;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SepStaticTileConfigRepository$loadTilesLocked$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ SepStaticTileConfigRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SepStaticTileConfigRepository$loadTilesLocked$2(SepStaticTileConfigRepository sepStaticTileConfigRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sepStaticTileConfigRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SepStaticTileConfigRepository$loadTilesLocked$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SepStaticTileConfigRepository$loadTilesLocked$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Throwable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OplusAbstractAppSettingsHandler.AnonymousClass1.C07051 c07051;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        OplusOnePartProvider.AnonymousClass1 anonymousClass1 = null;
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 8;
        try {
            try {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.this$0.contextInstance.getSysUiContext().getAssets().open("septiles_contain_allsystem_config.json"), Charsets.UTF_8), 8192);
                    SepStaticTileConfigRepository sepStaticTileConfigRepository = this.this$0;
                    try {
                        JSONArray jSONArray = new JSONArray(TextStreamsKt.readText(bufferedReader));
                        int length = jSONArray.length();
                        int i2 = 0;
                        int i3 = 0;
                        while (i3 < length) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i3);
                            String string = jSONObject.getString("spec");
                            if (TextUtils.isEmpty(string)) {
                                LogUtil.w$default(LogUtil.TAG_QS, "SepStaticTileConfigRepository", "loadTilesLocked: " + string + " is invalid " + i3 + "!", anonymousClass1, i);
                            } else {
                                sepStaticTileConfigRepository.getClass();
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("defaultSize");
                                SpanSize spanSize = jSONArrayOptJSONArray != null ? SpanCache.INSTANCE.spanSize(jSONArrayOptJSONArray.getInt(i2), jSONArrayOptJSONArray.getInt(1)) : TileStaticConfig.Companion.getDEFAULT_SIZE();
                                List listAccess$getSupportSizesFromJson = SepStaticTileConfigRepository.access$getSupportSizesFromJson(sepStaticTileConfigRepository, jSONObject);
                                string.getClass();
                                TileStaticConfig tileStaticConfig = new TileStaticConfig(string, spanSize, listAccess$getSupportSizesFromJson);
                                if (tileStaticConfig.isValid()) {
                                    linkedHashMap.put(string, tileStaticConfig);
                                } else {
                                    LogUtil.w$default(LogUtil.TAG_QS, "SepStaticTileConfigRepository", "loadTilesLocked: " + string + " is invalid! " + i3 + " " + spanSize, null, 8);
                                }
                            }
                            i3++;
                            anonymousClass1 = null;
                            i = 8;
                            i2 = 0;
                        }
                        CloseableKt.closeFinally(bufferedReader, anonymousClass1);
                        return linkedHashMap;
                    } finally {
                    }
                } catch (IOException e) {
                    e = e;
                    i = 8;
                    c07051 = null;
                    LogUtil.e$default(LogUtil.TAG_QS, "SepStaticTileConfigRepository", "loadStockTiles failed! " + e, c07051, i);
                    return linkedHashMap;
                }
            } catch (IOException e2) {
                e = e2;
                c07051 = null;
            }
        } catch (JSONException e3) {
            LogUtil.e$default(LogUtil.TAG_QS, "SepStaticTileConfigRepository", "loadStockTiles failed! " + e3, null, 8);
            return linkedHashMap;
        }
    }
}
