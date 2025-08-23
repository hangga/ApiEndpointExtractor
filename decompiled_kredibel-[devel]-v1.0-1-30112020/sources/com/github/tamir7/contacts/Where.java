package com.github.tamir7.contacts;

import android.database.DatabaseUtils;
import java.util.List;

/* loaded from: classes.dex */
final class Where {
    private StringBuilder where;

    private Where(String str, String str2, Operator operator) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(operator.toString());
        sb.append(str2);
        this.where = sb;
    }

    private Where(String str, List<?> list, Operator operator) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(operator);
        sb.append("(");
        this.where = sb;
        boolean z = true;
        for (Object obj : list) {
            if (z) {
                z = false;
            } else {
                this.where.append(", ");
            }
            this.where.append(toSafeString(obj));
        }
        this.where.append(")");
    }

    static Where in(String str, List<?> list) {
        return new Where(str, list, Operator.In);
    }

    static Where in(String str, String str2) {
        return new Where(str, str2, Operator.In);
    }

    static Where notIn(String str, List<?> list) {
        return new Where(str, list, Operator.NotIn);
    }

    static Where equalTo(String str, Object obj) {
        return new Where(str, toSafeString(obj), Operator.Equal);
    }

    static Where startsWith(String str, Object obj) {
        return new Where(str, String.format("'%s%%'", obj.toString()), Operator.Like);
    }

    static Where endsWith(String str, Object obj) {
        return new Where(str, String.format("'%%%s'", obj.toString()), Operator.Like);
    }

    static Where contains(String str, Object obj) {
        return new Where(str, String.format("'%%%s%%'", obj.toString()), Operator.Like);
    }

    static Where doesNotStartWith(String str, Object obj) {
        return new Where(str, String.format("'%s%%'", obj.toString()), Operator.NotLike);
    }

    static Where notEqualTo(String str, Object obj) {
        return new Where(str, toSafeString(obj), Operator.NotEqual);
    }

    static Where greaterThan(String str, Object obj) {
        return new Where(str, toSafeString(obj), Operator.GreaterThan);
    }

    static Where greaterThanOrEqual(String str, Object obj) {
        return new Where(str, toSafeString(obj), Operator.GreaterThanOrEqual);
    }

    static Where lessThan(String str, Object obj) {
        return new Where(str, toSafeString(obj), Operator.LessThan);
    }

    static Where lessThanOrEqual(String str, Object obj) {
        return new Where(str, toSafeString(obj), Operator.LessThanOrEqual);
    }

    static Where is(String str, Object obj) {
        return new Where(str, toSafeString(obj), Operator.Is);
    }

    static Where isNot(String str, Object obj) {
        return new Where(str, toSafeString(obj), Operator.IsNot);
    }

    Where and(Where where) {
        this.where = new StringBuilder(String.format("( %s AND %s )", this.where.toString(), where.toString()));
        return this;
    }

    Where or(Where where) {
        this.where = new StringBuilder(String.format("( %s OR %s )", this.where.toString(), where.toString()));
        return this;
    }

    private static String toSafeString(Object obj) {
        boolean z = obj instanceof String;
        String string = obj.toString();
        return z ? DatabaseUtils.sqlEscapeString(string) : string;
    }

    public String toString() {
        return this.where.toString();
    }

    private enum Operator {
        Equal("="),
        NotEqual("!="),
        GreaterThan(">"),
        GreaterThanOrEqual(">="),
        LessThan("<"),
        LessThanOrEqual("<="),
        Like(" LIKE "),
        NotLike(" NOT LIKE "),
        Is(" IS "),
        IsNot(" IS NOT "),
        In(" IN "),
        NotIn(" NOT IN ");

        private final String value;

        Operator(String str) {
            this.value = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }
}
