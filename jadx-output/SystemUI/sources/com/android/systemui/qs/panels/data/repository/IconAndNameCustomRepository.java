package com.android.systemui.qs.panels.data.repository;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import com.android.systemui.qs.panels.data.repository.AppIconRepository;
import com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepository;
import com.android.systemui.settings.UserTracker;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IconAndNameCustomRepository {
    private static final Companion Companion = new Companion();
    private final AppIconRepository.Factory appIconRepositoryFactory;
    private final CoroutineContext backgroundContext;
    private final InstalledTilesComponentRepository installedTilesComponentRepository;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository$getCustomTileData$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IconAndNameCustomRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r14.label
                r1 = 0
                if (r0 != 0) goto Lf9
                kotlin.ResultKt.throwOnFailure(r15)
                com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository r15 = com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository.this
                com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepository r15 = com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository.access$getInstalledTilesComponentRepository$p(r15)
                com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository r0 = com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository.this
                com.android.systemui.settings.UserTracker r0 = com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository.access$getUserTracker$p(r0)
                int r0 = r0.getUserId()
                java.util.List r15 = r15.getInstalledTilesServiceInfos(r0)
                com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository r0 = com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository.this
                com.android.systemui.settings.UserTracker r0 = com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository.access$getUserTracker$p(r0)
                android.content.Context r0 = r0.getUserContext()
                android.content.pm.PackageManager r0 = r0.getPackageManager()
                com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository r2 = com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository.this
                com.android.systemui.qs.panels.data.repository.AppIconRepository$Factory r2 = com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository.access$getAppIconRepositoryFactory$p(r2)
                com.android.systemui.qs.panels.data.repository.AppIconRepository r2 = r2.create()
                java.lang.Iterable r15 = (java.lang.Iterable) r15
                com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository r14 = com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository.this
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.Iterator r15 = r15.iterator()
            L44:
                boolean r4 = r15.hasNext()
                if (r4 == 0) goto Lf8
                java.lang.Object r4 = r15.next()
                android.content.pm.ServiceInfo r4 = (android.content.pm.ServiceInfo) r4
                com.android.systemui.qs.pipeline.shared.TileSpec$Companion r5 = com.android.systemui.qs.pipeline.shared.TileSpec.Companion
                android.content.ComponentName r6 = r4.getComponentName()
                com.android.systemui.qs.pipeline.shared.TileSpec$CustomTileSpec r8 = r5.create(r6)
                java.lang.CharSequence r5 = r4.loadLabel(r0)
                android.graphics.drawable.Drawable r6 = r4.loadIcon(r0)
                if (r6 == 0) goto L69
                android.graphics.drawable.Drawable r6 = r14.scaleDownIfBitmap(r6)
                goto L6a
            L69:
                r6 = r1
            L6a:
                android.content.pm.ApplicationInfo r7 = r4.applicationInfo
                java.lang.CharSequence r7 = r7.loadLabel(r0)
                android.os.Bundle r9 = r4.metaData
                if (r9 == 0) goto L90
                r14.getClass()
                boolean r10 = com.android.internal.hidden_from_bootclasspath.android.service.quicksettings.Flags.quicksettingsTileCategories()
                if (r10 == 0) goto L8a
                java.lang.String r10 = "android.service.quicksettings.TILE_CATEGORY"
                java.lang.String r9 = r9.getString(r10)
                if (r9 == 0) goto L8a
                com.android.systemui.qs.shared.model.TileCategory r9 = com.android.systemui.qs.shared.model.TileCategoryKt.tileCategoryFor(r9)
                goto L8b
            L8a:
                r9 = r1
            L8b:
                if (r9 != 0) goto L8e
                goto L90
            L8e:
                r13 = r9
                goto La1
            L90:
                android.content.pm.ApplicationInfo r9 = r4.applicationInfo
                boolean r9 = r9.isSystemApp()
                r14.getClass()
                if (r9 == 0) goto L9e
                com.android.systemui.qs.shared.model.TileCategory r9 = com.android.systemui.qs.shared.model.TileCategory.PROVIDED_BY_SYSTEM_APP
                goto L8e
            L9e:
                com.android.systemui.qs.shared.model.TileCategory r9 = com.android.systemui.qs.shared.model.TileCategory.PROVIDED_BY_APP
                goto L8e
            La1:
                android.content.pm.ApplicationInfo r9 = r4.applicationInfo
                boolean r9 = r9.isSystemApp()
                if (r9 == 0) goto Lab
            La9:
                r12 = r1
                goto Lc5
            Lab:
                android.content.pm.ApplicationInfo r4 = r4.applicationInfo
                com.android.systemui.common.shared.model.Icon$Loaded r4 = r2.loadIcon(r4)
                if (r4 == 0) goto La9
                r14.getClass()
                android.graphics.drawable.Drawable r9 = r4.getDrawable()
                android.graphics.drawable.Drawable r9 = r14.scaleDownIfBitmap(r9)
                r10 = 14
                com.android.systemui.common.shared.model.Icon$Loaded r4 = com.android.systemui.common.shared.model.Icon.Loaded.copy$default(r4, r9, r1, r10)
                r12 = r4
            Lc5:
                if (r6 == 0) goto Lf0
                r4 = r7
                com.android.systemui.qs.panels.shared.model.EditTileData r7 = new com.android.systemui.qs.panels.shared.model.EditTileData
                com.android.systemui.common.shared.model.Icon$Loaded r9 = new com.android.systemui.common.shared.model.Icon$Loaded
                com.android.systemui.common.shared.model.ContentDescription$Loaded r10 = new com.android.systemui.common.shared.model.ContentDescription$Loaded
                java.lang.String r11 = r5.toString()
                r10.<init>(r11)
                r11 = 12
                r9.<init>(r6, r10, r1, r11)
                com.android.systemui.common.shared.model.Text$Loaded r10 = new com.android.systemui.common.shared.model.Text$Loaded
                java.lang.String r5 = r5.toString()
                r10.<init>(r5)
                com.android.systemui.common.shared.model.Text$Loaded r11 = new com.android.systemui.common.shared.model.Text$Loaded
                java.lang.String r4 = r4.toString()
                r11.<init>(r4)
                r7.<init>(r8, r9, r10, r11, r12, r13)
                goto Lf1
            Lf0:
                r7 = r1
            Lf1:
                if (r7 == 0) goto L44
                r3.add(r7)
                goto L44
            Lf8:
                return r3
            Lf9:
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r14)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public IconAndNameCustomRepository(InstalledTilesComponentRepository installedTilesComponentRepository, UserTracker userTracker, CoroutineContext coroutineContext, AppIconRepository.Factory factory) {
        this.installedTilesComponentRepository = installedTilesComponentRepository;
        this.userTracker = userTracker;
        this.backgroundContext = coroutineContext;
        this.appIconRepositoryFactory = factory;
    }

    public final Object getCustomTileData(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(null), continuation);
    }

    public final Drawable scaleDownIfBitmap(Drawable drawable) {
        if (!(drawable instanceof BitmapDrawable)) {
            return drawable;
        }
        return new BitmapDrawable(this.userTracker.getUserContext().getResources(), Icon.scaleDownIfNecessary(((BitmapDrawable) drawable).getBitmap(), 4096, 4096));
    }
}
