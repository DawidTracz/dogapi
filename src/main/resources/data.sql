INSERT INTO dogs (id, name, breed, supplier, badge_id, gender, birth_date, date_acquired, current_status, leaving_date, leaving_reason, kennelling_characteristic, deleted)
VALUES
  ('11111111-1111-1111-1111-111111111111', 'Rex', 'German Shepherd', 'Kennels',
   '001', 'MALE', '2019-03-10', '2020-01-15',
   'IN_SERVICE', '2024-05-01', 'TRANSFERRED',
   'Guarded with other males', FALSE),
  ('22222222-2222-2222-2222-222222222222', 'Bella', 'Labrador', 'Breeders',
   '002', 'FEMALE', '2020-06-21', '2021-02-01', 'IN_TRAINING',
   '2025-05-01', 'KIA', 'Friendly with children', FALSE),
  ('33333333-3333-3333-3333-333333333333', 'Max', 'York', 'Kennels',
   '003', 'MALE', '2018-11-05', '2019-07-12', 'RETIRED',

   '2024-05-01', 'RETIRED_REHOUSED', 'Needs extra exercise',
   FALSE);
