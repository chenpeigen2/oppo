package com.oplus.pantanal.seedling.convertor;

import com.oplus.pantanal.seedling.bean.SeedlingCardEvent;
import com.oplus.pantanal.seedling.translator.SeedlingDataTranslator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ByteArrayToCardEventConvertor implements IConvertor<byte[], SeedlingCardEvent> {
    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public byte[] from(SeedlingCardEvent seedlingCardEvent) {
        return SeedlingDataTranslator.INSTANCE.encodeSeedlingCardEvent(seedlingCardEvent);
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public SeedlingCardEvent to(byte[] bArr) {
        return SeedlingDataTranslator.INSTANCE.decodeSeedlingCardEvent(bArr);
    }
}
