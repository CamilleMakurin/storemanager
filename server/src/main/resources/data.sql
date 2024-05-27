insert into user (id, name, password, role) values ('3aa22301-708d-487d-a5c3-926f6cf5d0b3', 'testUser1', 'testUser1Pswrd', 'ADMIN');
insert into user (id, name, password, role) values ('32c533ff-8ee8-4822-85ab-90de8040105f', 'testUser2', 'testUser2Pswrd', 'USER');
insert into user (id, name, password, role) values ('c4ec1e7b-ba28-4f04-91e1-61fc1b96f169', 'testUser3', 'testUser3Pswrd', 'USER');
insert into user (id, name, password, role) values ('32c533ff-8ee8-4822-85ab-90de8020505d', 'u1', '123', 'USER');

insert into product_tag (id, tag_name, user_id) values ('6cb23689-92ef-40ca-9a32-ef04084d3fad', 'testUser1_tag1', '3aa22301-708d-487d-a5c3-926f6cf5d0b3');
insert into product_tag (id, tag_name, user_id) values ('d24180ac-34fe-4248-84a3-a7c8d6c5335f', 'testUser1_tag2', '3aa22301-708d-487d-a5c3-926f6cf5d0b3');
insert into product_tag (id, tag_name, user_id) values ('4373019d-0858-4291-b6b1-ad94f86cd9a4', 'testUser1_tag3', '3aa22301-708d-487d-a5c3-926f6cf5d0b3');

insert into product_tag (id, tag_name, user_id) values ('58b4d20f-48a3-423a-a837-09161d1f393b', 'testUser2_tag1', '32c533ff-8ee8-4822-85ab-90de8040105f');
insert into product_tag (id, tag_name, user_id) values ('5834fecf-f71b-4724-b9a6-a4c45e65d1f1', 'testUser2_tag2', '32c533ff-8ee8-4822-85ab-90de8040105f');
insert into product_tag (id, tag_name, user_id) values ('d4a5f62c-bead-4d66-81cc-f0ddc4eded4c', 'testUser2_tag3', '32c533ff-8ee8-4822-85ab-90de8040105f');

insert into product (id, image_link, name, price, price_per_kg, source) values ('53709577-4a8c-4715-96ee-c52ae8fa1c83', 'n/a', 'MockProduct1', '1 eur', '1 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('60efd149-fbd9-49b4-99f2-d179a59d5589', 'n/a', 'MockProduct2', '2 eur', '2 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('65a81532-0572-425c-933d-bf7cb8a50952', 'n/a', 'MockProduct3', '3 eur', '3 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('4a9f9e03-d494-4a48-acc4-e2828d70edce', 'n/a', 'MockProduct4', '4 eur', '4 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('e749f346-5006-4696-9fb6-bd7d5b12f70f', 'n/a', 'MockProduct5', '5 eur', '5 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('acf527ed-1bf1-4928-98ef-2c76b85e4604', 'n/a', 'MockProduct6', '6 eur', '6 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('beab8dcb-5741-49fa-82e2-2a51b6c187a4', 'n/a', 'MockProduct7', '7 eur', '7 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('9b8cd9aa-3dc0-4bbf-a47a-7740ac48d3b5', 'n/a', 'MockProduct8', '8 eur', '8 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('9b9a6aab-23e7-4664-b352-b7171c812d30', 'n/a', 'MockProduct9', '9 eur', '9 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('561c767e-710f-4e51-afd9-68e46128bb08', 'n/a', 'MockProduct10', '10 eur', '10 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('1176bef7-c242-4e76-bda9-775acc826e14', 'n/a', 'MockProduct11', '11 eur', '11 eur/kg', 'MOCK1');
insert into product (id, image_link, name, price, price_per_kg, source) values ('cf4ed216-e7e0-40d4-8ad3-b72a9b85fafb', 'n/a', 'MockProduct12', '12 eur', '12 eur/kg', 'MOCK1');

insert into product_tag_products (product_tag_id, products_id) values ('6cb23689-92ef-40ca-9a32-ef04084d3fad', '53709577-4a8c-4715-96ee-c52ae8fa1c83');
insert into product_tag_products (product_tag_id, products_id) values ('6cb23689-92ef-40ca-9a32-ef04084d3fad', '60efd149-fbd9-49b4-99f2-d179a59d5589');
insert into product_tag_products (product_tag_id, products_id) values ('6cb23689-92ef-40ca-9a32-ef04084d3fad', '65a81532-0572-425c-933d-bf7cb8a50952');

insert into product_tag_products (product_tag_id, products_id) values ('d24180ac-34fe-4248-84a3-a7c8d6c5335f', '60efd149-fbd9-49b4-99f2-d179a59d5589');
insert into product_tag_products (product_tag_id, products_id) values ('d24180ac-34fe-4248-84a3-a7c8d6c5335f', '4a9f9e03-d494-4a48-acc4-e2828d70edce');
insert into product_tag_products (product_tag_id, products_id) values ('d24180ac-34fe-4248-84a3-a7c8d6c5335f', 'beab8dcb-5741-49fa-82e2-2a51b6c187a4');

insert into product_tag_products (product_tag_id, products_id) values ('4373019d-0858-4291-b6b1-ad94f86cd9a4', 'cf4ed216-e7e0-40d4-8ad3-b72a9b85fafb');
insert into product_tag_products (product_tag_id, products_id) values ('4373019d-0858-4291-b6b1-ad94f86cd9a4', '561c767e-710f-4e51-afd9-68e46128bb08');
insert into product_tag_products (product_tag_id, products_id) values ('4373019d-0858-4291-b6b1-ad94f86cd9a4', '9b8cd9aa-3dc0-4bbf-a47a-7740ac48d3b5');

insert into product_tag_products (product_tag_id, products_id) values ('58b4d20f-48a3-423a-a837-09161d1f393b', '9b9a6aab-23e7-4664-b352-b7171c812d30');
insert into product_tag_products (product_tag_id, products_id) values ('58b4d20f-48a3-423a-a837-09161d1f393b', '1176bef7-c242-4e76-bda9-775acc826e14');
insert into product_tag_products (product_tag_id, products_id) values ('58b4d20f-48a3-423a-a837-09161d1f393b', 'e749f346-5006-4696-9fb6-bd7d5b12f70f');

insert into product_tag_products (product_tag_id, products_id) values ('5834fecf-f71b-4724-b9a6-a4c45e65d1f1', '4a9f9e03-d494-4a48-acc4-e2828d70edce');
insert into product_tag_products (product_tag_id, products_id) values ('5834fecf-f71b-4724-b9a6-a4c45e65d1f1', '9b9a6aab-23e7-4664-b352-b7171c812d30');
insert into product_tag_products (product_tag_id, products_id) values ('5834fecf-f71b-4724-b9a6-a4c45e65d1f1', '561c767e-710f-4e51-afd9-68e46128bb08');

insert into product_tag_products (product_tag_id, products_id) values ('d4a5f62c-bead-4d66-81cc-f0ddc4eded4c', '9b8cd9aa-3dc0-4bbf-a47a-7740ac48d3b5');
insert into product_tag_products (product_tag_id, products_id) values ('d4a5f62c-bead-4d66-81cc-f0ddc4eded4c', '60efd149-fbd9-49b4-99f2-d179a59d5589');
insert into product_tag_products (product_tag_id, products_id) values ('d4a5f62c-bead-4d66-81cc-f0ddc4eded4c', '561c767e-710f-4e51-afd9-68e46128bb08');