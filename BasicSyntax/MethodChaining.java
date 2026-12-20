public class MethodChaining {
    static class QueryBuilder {
        private final StringBuilder sql = new StringBuilder();

        public QueryBuilder select(String columns) {
            sql.append("SELECT ").append(columns);
            return this;
        }

        public QueryBuilder from(String table) {
            sql.append(" FROM ").append(table);
            return this;
        }

        public QueryBuilder where(String condition) {
            sql.append(" WHERE ").append(condition);
            return this;
        }

        public String build() {
            return sql.toString();
        }

        static {
            System.out.println("Static Initialzed");
        }

        {
            System.out.println("Initialzed");
        }
    }

    public static void main(String[] args) {

        String query = new QueryBuilder()
                .select("id, email")
                .from("users")
                .where("active == true")
                .build();
        QueryBuilder q1 = new QueryBuilder();
    }
}
