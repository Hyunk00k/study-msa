// init-mongo.js
db = db.getSiblingDB('zipkin'); // zipkin 데이터베이스 선택

// 예시: 필요한 컬렉션 생성 (기본적으로 Zipkin은 자동으로 컬렉션을 관리함)
db.createCollection('traces');
db.createCollection('dependencies');
