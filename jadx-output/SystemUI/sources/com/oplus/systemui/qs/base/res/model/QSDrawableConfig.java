package com.oplus.systemui.qs.base.res.model;

import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface QSDrawableConfig {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Empty implements QSDrawableConfig {
        public static final Empty INSTANCE = new Empty();

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getDefaultTypeBuilder() {
            return super.getDefaultTypeBuilder();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getSepHighlightIconBgBuilder() {
            return super.getSepHighlightIconBgBuilder();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getSepHighlightTypeBuilder() {
            return super.getSepHighlightTypeBuilder();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getSepTileTypeBuilder() {
            return super.getSepTileTypeBuilder();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getStaticTypeBgBuilder() {
            return super.getStaticTypeBgBuilder();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getStdHighLightTypeBuilder() {
            return super.getStdHighLightTypeBuilder();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getStdTileTypeBuilder() {
            return super.getStdTileTypeBuilder();
        }
    }

    default QSDrawableBuilder getDefaultTypeBuilder() {
        return QSDrawableBuilder.Empty.INSTANCE;
    }

    default QSDrawableBuilder getSepHighlightIconBgBuilder() {
        return QSDrawableBuilder.Empty.INSTANCE;
    }

    default QSDrawableBuilder getSepHighlightTypeBuilder() {
        return getSepTileTypeBuilder();
    }

    default QSDrawableBuilder getSepTileTypeBuilder() {
        return getStdTileTypeBuilder();
    }

    default QSDrawableBuilder getStaticTypeBgBuilder() {
        return QSDrawableBuilder.Empty.INSTANCE;
    }

    default QSDrawableBuilder getStdHighLightTypeBuilder() {
        return getStdTileTypeBuilder();
    }

    default QSDrawableBuilder getStdTileTypeBuilder() {
        return QSDrawableBuilder.Empty.INSTANCE;
    }
}
