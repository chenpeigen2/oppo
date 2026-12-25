package com.android.systemui.qs.tiles.impl.night.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel;
import java.lang.invoke.VarHandle;
import java.time.format.DateTimeFormatter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NightDisplayTileMapper implements QSTileDataToStateMapper {
    private static final Companion Companion = new Companion();
    private static final DateTimeFormatter formatter12Hour = DateTimeFormatter.ofPattern("hh:mm a");
    private static final DateTimeFormatter formatter24Hour = DateTimeFormatter.ofPattern("HH:mm");
    private static final TileSpec spec = TileSpec.Companion.create("night");
    private final QSTileLogger logger;
    private final Resources resources;
    private final Resources.Theme theme;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DateTimeFormatter getFormatter12Hour() {
            return NightDisplayTileMapper.formatter12Hour;
        }

        public final DateTimeFormatter getFormatter24Hour() {
            return NightDisplayTileMapper.formatter24Hour;
        }

        public final TileSpec getSpec() {
            return NightDisplayTileMapper.spec;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0096 A[Catch: DateTimeException -> 0x0099, TryCatch #0 {DateTimeException -> 0x0099, blocks: (B:31:0x0090, B:33:0x0096, B:37:0x009d, B:36:0x009b), top: B:48:0x0090 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b A[Catch: DateTimeException -> 0x0099, TryCatch #0 {DateTimeException -> 0x0099, blocks: (B:31:0x0090, B:33:0x0096, B:37:0x009d, B:36:0x009b), top: B:48:0x0090 }] */
    /* renamed from: $r8$lambda$hXmjZ1YA1fzNWmfHf-WXAAcTuo0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m6540$r8$lambda$hXmjZ1YA1fzNWmfHfWXAAcTuo0(com.android.systemui.qs.tiles.impl.night.ui.mapper.NightDisplayTileMapper r5, com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel r6, com.android.systemui.qs.tiles.base.shared.model.QSTileState.Builder r7) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.night.ui.mapper.NightDisplayTileMapper.m6540$r8$lambda$hXmjZ1YA1fzNWmfHfWXAAcTuo0(com.android.systemui.qs.tiles.impl.night.ui.mapper.NightDisplayTileMapper, com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel, com.android.systemui.qs.tiles.base.shared.model.QSTileState$Builder):kotlin.Unit");
    }

    public NightDisplayTileMapper(Resources resources, Resources.Theme theme, QSTileLogger qSTileLogger) {
        this.resources = resources;
        this.theme = theme;
        this.logger = qSTileLogger;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, NightDisplayTileModel nightDisplayTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        NightDisplayTileMapper$$ExternalSyntheticLambda0 nightDisplayTileMapper$$ExternalSyntheticLambda0 = new NightDisplayTileMapper$$ExternalSyntheticLambda0();
        nightDisplayTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        nightDisplayTileMapper$$ExternalSyntheticLambda0.f$1 = nightDisplayTileModel;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, nightDisplayTileMapper$$ExternalSyntheticLambda0);
    }
}
