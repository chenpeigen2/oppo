package com.oplus.pantanal.seedling.convertor;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingCardSizeEnum;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.bean.SeedlingSubscribeTypeEnum;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.util.ExtsKt;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WidgetCodeToSeedlingCardConvertor implements IConvertor<String, SeedlingCard> {
    private static final int CARD_CARD_SIZE_INDEX = 5;
    private static final int CARD_ID_INDEX = 0;
    private static final int CARD_INDEX_INDEX = 1;
    public static final String CARD_PREFIX = "card:";
    public static final String CARD_SPLIT = "&";
    private static final int CARD_SUBSCRIBE_TYPE_INDEX = 4;
    public static final Companion Companion = new Companion(null);
    private static final int ENTRANCE_INDEX = 6;
    private static final int HOST_ID_INDEX = 2;
    private static final int PAGE_ID_INDEX = 7;
    private static final int SERVICE_ID_INDEX = 3;
    public static final int SERVICE_INSTANCE_ID_INDEX = 9;
    private static final int UPK_VERSION_CODE_INDEX = 8;

    private final String getValue(List<String> list, int i) {
        if (i < list.size()) {
            return list.get(i);
        }
        Logger.INSTANCE.i(Constants.TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, list.size(), "index = ", ",size = "));
        return null;
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public String from(SeedlingCard seedlingCard) {
        return ExtsKt.formatSeedlingCard(Integer.valueOf(seedlingCard.getCardId()), Integer.valueOf(seedlingCard.getCardIndex()), Integer.valueOf(seedlingCard.getHostId$seedling_support_manualRelease()), seedlingCard.getServiceId(), Integer.valueOf(seedlingCard.getSubscribeType().getTypeCode()), Integer.valueOf(seedlingCard.getSize().getSizeCode()), Integer.valueOf(seedlingCard.getHost().getHostId()), seedlingCard.getPageId(), Long.valueOf(seedlingCard.getUpkVersionCode()), seedlingCard.getServiceInstanceId());
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public SeedlingCard to(String str) {
        List<String> listSplit$default;
        String str2 = str;
        Logger.INSTANCE.i(Constants.TAG, "SeedlingCardId(data) = " + str2);
        if (!StringsKt__StringsJVMKt.startsWith(str2, CARD_PREFIX, false)) {
            str2 = null;
        }
        if (str2 == null || (listSplit$default = StringsKt__StringsKt.split$default(str2.substring(5), new String[]{CARD_SPLIT}, 0, 6)) == null) {
            return new SeedlingCard("", 0, 0, 0, SeedlingHostEnum.Unknown, SeedlingSubscribeTypeEnum.Unknown, SeedlingCardSizeEnum.Unknown, "", 0L, "");
        }
        String value = getValue(listSplit$default, 3);
        String str3 = value == null ? "" : value;
        String value2 = getValue(listSplit$default, 0);
        int i = value2 != null ? ExtsKt.parseInt(value2) : 0;
        String value3 = getValue(listSplit$default, 1);
        int i2 = value3 != null ? ExtsKt.parseInt(value3) : 0;
        String value4 = getValue(listSplit$default, 2);
        int i3 = value4 != null ? ExtsKt.parseInt(value4) : 0;
        SeedlingHostEnum.Companion companion = SeedlingHostEnum.Companion;
        String value5 = getValue(listSplit$default, 6);
        SeedlingHostEnum seedlingHostEnumCreate = companion.create(value5 != null ? ExtsKt.parseInt(value5) : SeedlingHostEnum.Unknown.getHostId());
        SeedlingSubscribeTypeEnum.Companion companion2 = SeedlingSubscribeTypeEnum.Companion;
        String value6 = getValue(listSplit$default, 4);
        SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnumCreate = companion2.create(value6 != null ? ExtsKt.parseInt(value6) : SeedlingSubscribeTypeEnum.Unknown.getTypeCode());
        SeedlingCardSizeEnum.Companion companion3 = SeedlingCardSizeEnum.Companion;
        String value7 = getValue(listSplit$default, 5);
        SeedlingCardSizeEnum seedlingCardSizeEnumCreate = companion3.create(value7 != null ? ExtsKt.parseInt(value7) : SeedlingCardSizeEnum.Unknown.getSizeCode());
        String value8 = getValue(listSplit$default, 9);
        String str4 = value8 == null ? "" : value8;
        String value9 = getValue(listSplit$default, 7);
        String str5 = value9 == null ? "" : value9;
        String value10 = getValue(listSplit$default, 8);
        return new SeedlingCard(str3, i, i2, i3, seedlingHostEnumCreate, seedlingSubscribeTypeEnumCreate, seedlingCardSizeEnumCreate, str5, value10 != null ? Long.parseLong(value10) : 0L, str4);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
