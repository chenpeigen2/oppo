package com.oplus.uxicon.ui.util;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusUxDrawableMappingHelper {
    public static final List a = new ArrayList();
    public static boolean b = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MappingXmlHandler extends DefaultHandler {
        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startElement(String str, String str2, String str3, Attributes attributes) {
            if (str2.equalsIgnoreCase("item")) {
                String value = attributes.getValue("package");
                if (TextUtils.isEmpty(value)) {
                    return;
                }
                ((ArrayList) OplusUxDrawableMappingHelper.a).add(value);
            }
        }
    }
}
