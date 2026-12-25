package com.android.systemui.dreams.data.repository;

import android.content.pm.PackageManager;
import com.android.systemui.dreams.shared.model.DreamAppModel;
import com.android.systemui.dreams.shared.model.DreamItemModel;
import com.android.systemui.dreams.shared.model.DreamPlaylistModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DreamRepositoryImpl$populateAppInfo$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ PackageManager $packageManager;
    final /* synthetic */ DreamPlaylistModel $playlist;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamRepositoryImpl$populateAppInfo$2(DreamPlaylistModel dreamPlaylistModel, PackageManager packageManager, Continuation continuation) {
        super(2, continuation);
        this.$playlist = dreamPlaylistModel;
        this.$packageManager = packageManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DreamRepositoryImpl$populateAppInfo$2(this.$playlist, this.$packageManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DreamRepositoryImpl$populateAppInfo$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List<DreamItemModel> dreams = this.$playlist.getDreams();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : dreams) {
            String packageName = ((DreamItemModel) obj2).getComponentName().getPackageName();
            Object arrayList = linkedHashMap.get(packageName);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(packageName, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        Set setKeySet = linkedHashMap.keySet();
        PackageManager packageManager = this.$packageManager;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iMapCapacity);
        for (Object obj3 : setKeySet) {
            String str = (String) obj3;
            linkedHashMap2.put(obj3, new DreamAppModel(packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)), packageManager.getLaunchIntentForPackage(str)));
        }
        List<DreamItemModel> dreams2 = this.$playlist.getDreams();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dreams2, 10));
        for (DreamItemModel dreamItemModel : dreams2) {
            arrayList2.add(dreamItemModel.copy(dreamItemModel.componentName, dreamItemModel.title, dreamItemModel.description, dreamItemModel.icon, dreamItemModel.previewImage, dreamItemModel.settingsActivity, (DreamAppModel) linkedHashMap2.get(dreamItemModel.getComponentName().getPackageName())));
        }
        DreamPlaylistModel dreamPlaylistModel = this.$playlist;
        return dreamPlaylistModel.copy(arrayList2, dreamPlaylistModel.activeIndex);
    }
}
