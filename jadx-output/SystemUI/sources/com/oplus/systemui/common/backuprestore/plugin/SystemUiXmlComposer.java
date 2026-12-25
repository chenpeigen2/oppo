package com.oplus.systemui.common.backuprestore.plugin;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.StringWriter;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SystemUiXmlComposer {
    public static final String FOLDER = DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder("Setting"), File.separator, "Systemui");
    public XmlSerializer mSerializer;
    public StringWriter mStringWriter;

    public String getXmlInfo() {
        StringWriter stringWriter = this.mStringWriter;
        if (stringWriter != null) {
            return stringWriter.toString();
        }
        return null;
    }
}
